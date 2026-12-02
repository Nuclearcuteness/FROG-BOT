package p445z3;

import java.util.ArrayList;
import java.util.Arrays;
import p195W6.AbstractC5444k;
import p449z7.C12492m;
import p449z7.C12493n;
import p449z7.EnumC12479M;

/* renamed from: z3.f */
/* loaded from: classes.dex */
public final class C12384f {

    /* renamed from: a */
    public boolean f52274a = true;

    /* renamed from: b */
    public boolean f52275b;

    /* renamed from: c */
    public Object f52276c;

    /* renamed from: d */
    public Object f52277d;

    /* renamed from: a */
    public C12493n m19621a() {
        return new C12493n(this.f52274a, this.f52275b, (String[]) this.f52276c, (String[]) this.f52277d);
    }

    /* renamed from: b */
    public void m19622b(String... strArr) {
        AbstractC5444k.m9028h(strArr, "cipherSuites");
        if (!this.f52274a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f52276c = (String[]) strArr.clone();
    }

    /* renamed from: c */
    public void m19623c(C12492m... c12492mArr) {
        AbstractC5444k.m9028h(c12492mArr, "cipherSuites");
        if (!this.f52274a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(c12492mArr.length);
        for (C12492m c12492m : c12492mArr) {
            arrayList.add(c12492m.f52692a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        m19622b((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* renamed from: d */
    public void m19624d(String... strArr) {
        AbstractC5444k.m9028h(strArr, "tlsVersions");
        if (!this.f52274a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f52277d = (String[]) strArr.clone();
    }

    /* renamed from: e */
    public void m19625e(EnumC12479M... enumC12479MArr) {
        if (!this.f52274a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(enumC12479MArr.length);
        for (EnumC12479M enumC12479M : enumC12479MArr) {
            arrayList.add(enumC12479M.f52623m);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        m19624d((String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
