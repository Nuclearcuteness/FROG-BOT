package p007A7;

import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p449z7.InterfaceC12497r;

/* renamed from: A7.a */
/* loaded from: classes3.dex */
public final class C0177a implements InterfaceC12497r {

    /* renamed from: b */
    public final String f630b;

    /* renamed from: c */
    public final ArrayList f631c;

    public C0177a(String str, ArrayList arrayList) {
        AbstractC5444k.m9028h(str, "dnsHostname");
        AbstractC5444k.m9028h(arrayList, "dnsServers");
        this.f630b = str;
        this.f631c = arrayList;
    }

    @Override // p449z7.InterfaceC12497r
    /* renamed from: a */
    public final List mo426a(String str) {
        AbstractC5444k.m9028h(str, "hostname");
        String str2 = this.f630b;
        if (AbstractC5444k.m9023c(str2, str)) {
            return this.f631c;
        }
        throw new UnknownHostException(AbstractC5147m.m8444o("BootstrapDns called for ", str, " instead of ", str2));
    }
}
