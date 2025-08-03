package dev.sba.codingburossibackend.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.Request;
import org.web3j.protocol.core.methods.response.EthAccounts;
import org.web3j.protocol.core.methods.response.EthBlockNumber;
import org.web3j.protocol.http.HttpService;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/web3")
public class Web3Controller {
    @GetMapping("")
    public String go(){
        Web3j web3 = Web3j.build(new HttpService("http://localhost:8545"));
        EthBlockNumber result = new EthBlockNumber();
        try {
            result = web3.ethBlockNumber()
                    .sendAsync()
                    .get();
            return Long.decode(result.getResult()).toString();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


    }
}
