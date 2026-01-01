package com.jichi.wx.controller;


import com.jichi.wx.handler.WxChatMsgFactory;
import com.jichi.wx.handler.WxChatMsgHandler;
import com.jichi.wx.utils.MessageUtil;
import com.jichi.wx.utils.SHA1;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@Slf4j
public class CallBackController {

    private static final String token = "addsada";

    @Resource
    private WxChatMsgFactory wxChatMsgFactory;

    @RequestMapping("/text")
    public String text(){
        return "text";
    }

    @GetMapping("/callback")
    public String calllback(@RequestParam("signature") String signature,
                            @RequestParam("timestamp") String timestamp,
                            @RequestParam("nonce") String nonce,
                            @RequestParam("echostr") String echostr){
        log.info("get验签请求参数：signature:{},timestamp:{},nonce:{},echostr:{}", signature, timestamp, nonce, echostr);
        String shaStr = SHA1.getSHA1(token, timestamp, nonce, "");
        if (shaStr.equals(signature)){
            return echostr;
        }
        return "unknown";
    }

    @PostMapping(value = "/callback",produces = "application/xml; charset=UTF-8")
    public String calllback(@RequestBody String requestBody,@RequestParam("signature") String signature,
                            @RequestParam("timestamp") String timestamp,
                            @RequestParam("nonce") String nonce,
                            @RequestParam(value = "msg_signature",required = false) String msgSignature){
        log.info("接收到微信的请求参数：signature:{},timestamp:{},nonce:{},requestBody:{}", signature, timestamp, nonce, requestBody);
        Map<String, String> msgMap = MessageUtil.parseXml(requestBody);
        String msgType = msgMap.get("MsgType");
        String event = msgMap.get("Event") == null ? "" : msgMap.get("Event");
        StringBuilder sb = new StringBuilder();
        sb.append(msgType);
        if (!StringUtils.isEmpty(event)){
            sb.append(".").append(event);
        }
        String msgTypeKey = sb.toString();
        WxChatMsgHandler wxChatMsgHandler = wxChatMsgFactory.getHandlerByType(msgTypeKey);
        if (wxChatMsgHandler == null){
            return "unknown";
        }
        String replyContent = wxChatMsgHandler.dealMsg(msgMap);
        return replyContent;
    }


}
