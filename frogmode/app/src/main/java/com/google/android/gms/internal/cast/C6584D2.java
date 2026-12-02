package com.google.android.gms.internal.cast;

import p008B.AbstractC0203L;
import p395t2.AbstractC10980c;

/* renamed from: com.google.android.gms.internal.cast.D2 */
/* loaded from: classes3.dex */
public final class C6584D2 implements InterfaceC6612K2 {

    /* renamed from: a */
    public final AbstractC6662X1 f26759a;

    /* renamed from: b */
    public final C6628O2 f26760b;

    /* renamed from: c */
    public final C6688d2 f26761c;

    public C6584D2(C6628O2 c6628o2, C6688d2 c6688d2, AbstractC6662X1 abstractC6662X1) {
        this.f26760b = c6628o2;
        this.f26761c = c6688d2;
        this.f26759a = abstractC6662X1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: a */
    public final int mo11756a(AbstractC6708i2 abstractC6708i2) {
        this.f26760b.getClass();
        abstractC6708i2.zzc.getClass();
        return 506991;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: b */
    public final boolean mo11757b(AbstractC6708i2 abstractC6708i2, AbstractC6708i2 abstractC6708i22) {
        this.f26760b.getClass();
        return abstractC6708i2.zzc.equals(abstractC6708i22.zzc);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: c */
    public final void mo11758c(Object obj, C6768x2 c6768x2) {
        this.f26761c.getClass();
        AbstractC0203L.m524y(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: d */
    public final void mo11759d(Object obj) {
        this.f26760b.getClass();
        C6624N2 c6624n2 = ((AbstractC6708i2) obj).zzc;
        if (c6624n2.f26866d) {
            c6624n2.f26866d = false;
        }
        throw AbstractC10980c.m17931m(obj);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: e */
    public final boolean mo11760e(Object obj) {
        this.f26761c.getClass();
        AbstractC0203L.m524y(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: f */
    public final void mo11761f(Object obj, Object obj2) {
        AbstractC6616L2.m11851o(this.f26760b, obj, obj2);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: g */
    public final int mo11762g(AbstractC6708i2 abstractC6708i2) {
        this.f26760b.getClass();
        C6624N2 c6624n2 = abstractC6708i2.zzc;
        int i8 = c6624n2.f26865c;
        if (i8 != -1) {
            return i8;
        }
        c6624n2.f26865c = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6612K2
    /* renamed from: h */
    public final AbstractC6708i2 mo11763h() {
        AbstractC6662X1 abstractC6662X1 = this.f26759a;
        return abstractC6662X1 instanceof AbstractC6708i2 ? (AbstractC6708i2) ((AbstractC6708i2) abstractC6662X1).mo11682h(4, null) : ((AbstractC6704h2) ((AbstractC6708i2) abstractC6662X1).mo11682h(5, null)).m11998b();
    }
}
