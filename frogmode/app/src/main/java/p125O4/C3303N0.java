package p125O4;

import java.io.Serializable;
import p041E6.C0914m;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;

/* renamed from: O4.N0 */
/* loaded from: classes3.dex */
public final class C3303N0 extends AbstractC3097c {

    /* renamed from: A */
    public /* synthetic */ Object f11867A;

    /* renamed from: B */
    public final /* synthetic */ C3355a1 f11868B;

    /* renamed from: C */
    public int f11869C;

    /* renamed from: p */
    public Object f11870p;

    /* renamed from: q */
    public Object f11871q;

    /* renamed from: r */
    public Object f11872r;

    /* renamed from: s */
    public Object f11873s;

    /* renamed from: t */
    public Object f11874t;

    /* renamed from: u */
    public Object f11875u;

    /* renamed from: v */
    public Object f11876v;

    /* renamed from: w */
    public Object f11877w;

    /* renamed from: x */
    public C3355a1 f11878x;

    /* renamed from: y */
    public String f11879y;

    /* renamed from: z */
    public int f11880z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3303N0(C3355a1 c3355a1, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f11868B = c3355a1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f11867A = obj;
        this.f11869C |= Integer.MIN_VALUE;
        Serializable m5985i = this.f11868B.m5985i(null, null, null, this);
        return m5985i == EnumC2975a.f10724m ? m5985i : new C0914m(m5985i);
    }
}
