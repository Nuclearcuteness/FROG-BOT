package p120N7;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: N7.a */
/* loaded from: classes3.dex */
public final class C3209a extends AbstractC4759u {

    /* renamed from: n */
    public final InterfaceC3212d f11575n;

    public C3209a(InterfaceC3212d interfaceC3212d) {
        AbstractC5444k.m9028h(interfaceC3212d, "trustRootIndex");
        this.f11575n = interfaceC3212d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C3209a) && AbstractC5444k.m9023c(((C3209a) obj).f11575n, this.f11575n);
    }

    public final int hashCode() {
        return this.f11575n.hashCode();
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: w */
    public final List mo4920w(String str, List list) {
        AbstractC5444k.m9028h(list, "chain");
        AbstractC5444k.m9028h(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        AbstractC5444k.m9027g(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        boolean z8 = false;
        for (int i8 = 0; i8 < 9; i8++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate mo4035a = this.f11575n.mo4035a(x509Certificate);
            if (mo4035a == null) {
                Iterator it = arrayDeque.iterator();
                AbstractC5444k.m9027g(it, "queue.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC5444k.m9026f(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (AbstractC5444k.m9023c(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate2.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate2);
                        } catch (GeneralSecurityException unused) {
                        }
                    }
                }
                if (!z8) {
                    throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                }
                return arrayList;
            }
            if (arrayList.size() > 1 || !x509Certificate.equals(mo4035a)) {
                arrayList.add(mo4035a);
            }
            if (AbstractC5444k.m9023c(mo4035a.getIssuerDN(), mo4035a.getSubjectDN())) {
                try {
                    mo4035a.verify(mo4035a.getPublicKey());
                    return arrayList;
                } catch (GeneralSecurityException unused2) {
                }
            }
            z8 = true;
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }
}
