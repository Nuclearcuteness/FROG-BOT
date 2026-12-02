package p120N7;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p195W6.AbstractC5444k;

/* renamed from: N7.b */
/* loaded from: classes3.dex */
public final class C3210b implements InterfaceC3212d {

    /* renamed from: a */
    public final LinkedHashMap f11576a;

    public C3210b(X509Certificate... x509CertificateArr) {
        AbstractC5444k.m9028h(x509CertificateArr, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            AbstractC5444k.m9027g(subjectX500Principal, "caCert.subjectX500Principal");
            Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((Set) obj).add(x509Certificate);
        }
        this.f11576a = linkedHashMap;
    }

    @Override // p120N7.InterfaceC3212d
    /* renamed from: a */
    public final X509Certificate mo4035a(X509Certificate x509Certificate) {
        Set set = (Set) this.f11576a.get(x509Certificate.getIssuerX500Principal());
        Object obj = null;
        if (set == null) {
            return null;
        }
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            try {
                x509Certificate.verify(((X509Certificate) next).getPublicKey());
                obj = next;
                break;
            } catch (Exception unused) {
            }
        }
        return (X509Certificate) obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C3210b) && AbstractC5444k.m9023c(((C3210b) obj).f11576a, this.f11576a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f11576a.hashCode();
    }
}
