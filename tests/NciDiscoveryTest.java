package org.nfcresearch.qpolllab;
public final class NciDiscoveryTest {
    private static void check(boolean value){if(!value)throw new AssertionError();}
    public static void main(String[] args){
        check(NciDiscovery.hasQPoll("210303017101"));
        check(NciDiscovery.hasQPoll("21030703000171010101"));
        check(!NciDiscovery.hasQPoll("210309040001010102010601"));
        check(!NciDiscovery.hasQPoll("210303010071"));
        check(!NciDiscovery.hasQPoll("2103030171"));
        check(!NciDiscovery.hasQPoll("210303027101"));
        check(!NciDiscovery.hasQPoll("bad"));
        check(NciDiscovery.hasQPoll("2103050200017101"));
        check(NciDiscovery.hasNfcA("2103050200017101"));
        check(!NciDiscovery.hasNfcA("210303017101"));
        check(!NciDiscovery.hasQPoll(null));
        check(!NciDiscovery.validPacket("210305020001710"));
        check(NciDiscovery.qtagResponseStatus("4F70023100")==0);
        check(NciDiscovery.qtagResponseStatus("4F70023101")==1);
        check(NciDiscovery.qtagResponseStatus("4F700100")==0);
        check(NciDiscovery.qtagResponseStatus("4F70023001")==-1);
        check(NciDiscovery.qtagResponseStatus("4F700231")==-1);
        System.out.println("NCI Q-Poll discovery tests passed");
    }
}
