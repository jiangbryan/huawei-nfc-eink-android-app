package org.nfcresearch.qpolllab;

public final class NciDiscovery {
    public static boolean validPacket(String packet){
        if(packet==null||packet.length()<6||(packet.length()&1)!=0||!packet.matches("[0-9A-F]+"))return false;
        return packet.length()==6+2*Integer.parseInt(packet.substring(4,6),16);
    }
    private static boolean hasTechnology(String packet,int tech){
        if(!validPacket(packet)||!packet.startsWith("2103")||packet.length()<8)return false;
        int length=Integer.parseInt(packet.substring(4,6),16),count=Integer.parseInt(packet.substring(6,8),16);
        if(length!=1+2*count)return false;
        for(int i=0;i<count;i++)if(Integer.parseInt(packet.substring(8+4*i,10+4*i),16)==tech)return true;
        return false;
    }
    public static boolean hasQPoll(String packet){return hasTechnology(packet,0x71);}
    public static boolean hasNfcA(String packet){return hasTechnology(packet,0x00);}
    // Existing ROM response plus public NXP QTagHandler.h's two-byte response.
    public static int qtagResponseStatus(String packet){
        if(!validPacket(packet))return -1;
        if(packet.startsWith("4F7001"))return Integer.parseInt(packet.substring(6,8),16);
        if(packet.startsWith("4F700231"))return Integer.parseInt(packet.substring(8,10),16);
        return -1;
    }
}
