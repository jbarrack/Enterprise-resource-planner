package org.example;


import org.w3c.dom.Node;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.*;
import java.util.Collections;

public class ScannerHTB {
    public static void main(String[] args) {
     String localmachine = "localhost";
     int [] porttoscan = {12,34,595};
     Arrays.stream(porttoscan).count();
     for(int localport : porttoscan){
         System.out.println(localport);
      }
    }
}