package p382r6;

import p356o6.C10353b;
import p356o6.C10354c;
import p356o6.InterfaceC10358g;

/* renamed from: r6.g */
/* loaded from: classes3.dex */
public final class C10804g implements InterfaceC10358g {

    /* renamed from: a */
    public boolean f45988a = false;

    /* renamed from: b */
    public boolean f45989b = false;

    /* renamed from: c */
    public C10354c f45990c;

    /* renamed from: d */
    public final C10802e f45991d;

    public C10804g(C10802e c10802e) {
        this.f45991d = c10802e;
    }

    @Override // p356o6.InterfaceC10358g
    /* renamed from: b */
    public final InterfaceC10358g mo16584b(String str) {
        if (this.f45988a) {
            throw new C10353b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f45988a = true;
        this.f45991d.m17344c(this.f45990c, str, this.f45989b);
        return this;
    }

    @Override // p356o6.InterfaceC10358g
    /* renamed from: c */
    public final InterfaceC10358g mo16585c(boolean z8) {
        if (this.f45988a) {
            throw new C10353b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f45988a = true;
        this.f45991d.m17343b(this.f45990c, z8 ? 1 : 0, this.f45989b);
        return this;
    }
}
