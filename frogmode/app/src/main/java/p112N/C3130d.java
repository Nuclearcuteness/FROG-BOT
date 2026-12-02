package p112N;

import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import p041E6.C0900B;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p235b1.EnumC6306h;

/* renamed from: N.d */
/* loaded from: classes3.dex */
public final class C3130d extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC3138l f11212n;

    /* renamed from: o */
    public final /* synthetic */ boolean f11213o;

    /* renamed from: p */
    public final /* synthetic */ EnumC6306h f11214p;

    /* renamed from: q */
    public final /* synthetic */ boolean f11215q;

    /* renamed from: r */
    public final /* synthetic */ long f11216r;

    /* renamed from: s */
    public final /* synthetic */ SuspendPointerInputElement f11217s;

    /* renamed from: t */
    public final /* synthetic */ int f11218t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3130d(InterfaceC3138l interfaceC3138l, boolean z8, EnumC6306h enumC6306h, boolean z9, long j8, SuspendPointerInputElement suspendPointerInputElement, int i8) {
        super(2);
        this.f11212n = interfaceC3138l;
        this.f11213o = z8;
        this.f11214p = enumC6306h;
        this.f11215q = z9;
        this.f11216r = j8;
        this.f11217s = suspendPointerInputElement;
        this.f11218t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f11218t | 1);
        SuspendPointerInputElement suspendPointerInputElement = this.f11217s;
        EnumC6306h enumC6306h = this.f11214p;
        boolean z8 = this.f11215q;
        AbstractC4002a.m7160b(this.f11212n, this.f11213o, enumC6306h, z8, this.f11216r, suspendPointerInputElement, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
