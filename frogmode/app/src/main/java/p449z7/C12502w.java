package p449z7;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0916o;
import p050F6.AbstractC1149r;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p290h4.C7572c;
import p442z0.AbstractC12295c;

/* renamed from: z7.w */
/* loaded from: classes.dex */
public final class C12502w {

    /* renamed from: a */
    public final EnumC12479M f52718a;

    /* renamed from: b */
    public final C12492m f52719b;

    /* renamed from: c */
    public final List f52720c;

    /* renamed from: d */
    public final C0916o f52721d;

    public C12502w(EnumC12479M enumC12479M, C12492m c12492m, List list, InterfaceC5040a interfaceC5040a) {
        this.f52718a = enumC12479M;
        this.f52719b = c12492m;
        this.f52720c = list;
        this.f52721d = AbstractC12295c.m19507B(new C7572c(interfaceC5040a));
    }

    /* renamed from: a */
    public final List m19767a() {
        return (List) this.f52721d.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12502w)) {
            return false;
        }
        C12502w c12502w = (C12502w) obj;
        return c12502w.f52718a == this.f52718a && AbstractC5444k.m9023c(c12502w.f52719b, this.f52719b) && AbstractC5444k.m9023c(c12502w.m19767a(), m19767a()) && AbstractC5444k.m9023c(c12502w.f52720c, this.f52720c);
    }

    public final int hashCode() {
        return this.f52720c.hashCode() + ((m19767a().hashCode() + ((this.f52719b.hashCode() + ((this.f52718a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> m19767a = m19767a();
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m19767a, 10));
        for (Certificate certificate : m19767a) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                AbstractC5444k.m9027g(type2, "type");
            }
            arrayList.add(type2);
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f52718a);
        sb.append(" cipherSuite=");
        sb.append(this.f52719b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f52720c;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                AbstractC5444k.m9027g(type, "type");
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
