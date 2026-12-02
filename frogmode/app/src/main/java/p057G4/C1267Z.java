package p057G4;

import java.util.Set;
import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;

/* renamed from: G4.Z */
/* loaded from: classes3.dex */
public final class C1267Z {

    /* renamed from: a */
    public final String f4375a;

    /* renamed from: b */
    public final C1262U f4376b;

    /* renamed from: c */
    public final byte[] f4377c;

    /* renamed from: d */
    public final String f4378d;

    /* renamed from: e */
    public final Set f4379e;

    /* renamed from: f */
    public EnumC1269a0 f4380f;

    /* renamed from: g */
    public String f4381g;

    /* renamed from: h */
    public byte[] f4382h;

    /* renamed from: i */
    public byte[] f4383i;

    /* renamed from: j */
    public boolean f4384j;

    /* renamed from: k */
    public boolean f4385k;

    public C1267Z(String str, C1262U c1262u, byte[] bArr, String str2) {
        Set m2244W = AbstractC1130L.m2244W("anilist", "mal");
        AbstractC5444k.m9028h(str, "deviceLabel");
        AbstractC5444k.m9028h(c1262u, "keyPair");
        AbstractC5444k.m9028h(bArr, "nonce");
        this.f4375a = str;
        this.f4376b = c1262u;
        this.f4377c = bArr;
        this.f4378d = str2;
        this.f4379e = m2244W;
        this.f4380f = EnumC1269a0.f4386m;
    }

    /* renamed from: a */
    public final void m2673a(EnumC1269a0 enumC1269a0) {
        EnumC1269a0 enumC1269a02 = this.f4380f;
        if (enumC1269a02 == enumC1269a0) {
            return;
        }
        m2674b("Expected " + enumC1269a0 + " but the session is " + enumC1269a02);
        throw null;
    }

    /* renamed from: b */
    public final void m2674b(String str) {
        this.f4380f = EnumC1269a0.f4391r;
        throw new C1263V(str);
    }
}
