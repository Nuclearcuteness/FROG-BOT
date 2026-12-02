package p449z7;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;

/* renamed from: z7.q */
/* loaded from: classes.dex */
public final class C12496q implements InterfaceC12497r {
    @Override // p449z7.InterfaceC12497r
    /* renamed from: a */
    public final List mo426a(String str) {
        AbstractC5444k.m9028h(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            AbstractC5444k.m9027g(allByName, "getAllByName(hostname)");
            return AbstractC1145n.m2288v0(allByName);
        } catch (NullPointerException e3) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e3);
            throw unknownHostException;
        }
    }
}
