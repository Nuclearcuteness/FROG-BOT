package p057G4;

import java.security.SecureRandom;
import p195W6.AbstractC5444k;

/* renamed from: G4.r */
/* loaded from: classes3.dex */
public final class C1289r {

    /* renamed from: a */
    public final String f4412a;

    /* renamed from: b */
    public final C1262U f4413b;

    /* renamed from: c */
    public final byte[] f4414c;

    /* renamed from: d */
    public final SecureRandom f4415d;

    /* renamed from: e */
    public EnumC1290s f4416e;

    /* renamed from: f */
    public String f4417f;

    /* renamed from: g */
    public String f4418g;

    /* renamed from: h */
    public String f4419h;

    /* renamed from: i */
    public byte[] f4420i;

    /* renamed from: j */
    public boolean f4421j;

    /* renamed from: k */
    public boolean f4422k;

    public C1289r(String str, C1262U c1262u, byte[] bArr) {
        SecureRandom secureRandom = new SecureRandom();
        AbstractC5444k.m9028h(str, "service");
        AbstractC5444k.m9028h(c1262u, "keyPair");
        AbstractC5444k.m9028h(bArr, "nonce");
        this.f4412a = str;
        this.f4413b = c1262u;
        this.f4414c = bArr;
        this.f4415d = secureRandom;
        this.f4416e = EnumC1290s.f4423m;
    }

    /* renamed from: a */
    public final void m2675a(EnumC1290s enumC1290s) {
        EnumC1290s enumC1290s2 = this.f4416e;
        if (enumC1290s2 == enumC1290s) {
            return;
        }
        m2676b("Expected " + enumC1290s + " but the session is " + enumC1290s2);
        throw null;
    }

    /* renamed from: b */
    public final void m2676b(String str) {
        this.f4416e = EnumC1290s.f4428r;
        throw new C1263V(str);
    }
}
