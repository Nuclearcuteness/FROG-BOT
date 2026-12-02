package p300i5;

import p041E6.C0900B;
import p117N4.C3172c;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;

/* renamed from: i5.I */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7874I implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f32434m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f32435n;

    public /* synthetic */ C7874I(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f32434m = i8;
        this.f32435n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8 = this.f32434m;
        C3172c c3172c = (C3172c) obj;
        String str = (String) obj2;
        ((Long) obj3).getClass();
        switch (i8) {
            case 0:
                AbstractC5444k.m9028h(c3172c, "failure");
                AbstractC5444k.m9028h(str, "<unused var>");
                this.f32435n.setValue(c3172c);
                break;
            case 1:
                AbstractC5444k.m9028h(c3172c, "<unused var>");
                AbstractC5444k.m9028h(str, "<unused var>");
                this.f32435n.setValue("Couldn't play this video. Try the link again.");
                break;
            default:
                AbstractC5444k.m9028h(c3172c, "problem");
                AbstractC5444k.m9028h(str, "<unused var>");
                this.f32435n.setValue(c3172c.m5556e(null));
                break;
        }
        return C0900B.f3255a;
    }
}
