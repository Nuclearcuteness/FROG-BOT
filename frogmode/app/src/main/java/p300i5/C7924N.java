package p300i5;

import java.io.Serializable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3389h0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: i5.N */
/* loaded from: classes3.dex */
public final class C7924N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32914q;

    /* renamed from: r */
    public /* synthetic */ Object f32915r;

    /* renamed from: s */
    public final /* synthetic */ boolean f32916s;

    /* renamed from: t */
    public final /* synthetic */ C3389h0 f32917t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7924N(boolean z8, C3389h0 c3389h0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32916s = z8;
        this.f32917t = c3389h0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7924N) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7924N c7924n = new C7924N(this.f32916s, this.f32917t, interfaceC2717d);
        c7924n.f32915r = obj;
        return c7924n;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32914q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f32915r;
            if (!this.f32916s) {
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                C3389h0 c3389h0 = this.f32917t;
                this.f32915r = c5146l02;
                this.f32914q = 1;
                Serializable m19417V = c12221l1.m19417V(c3389h0.f12232a, this);
                if (m19417V == enumC2975a) {
                    return enumC2975a;
                }
                c5146l0 = c5146l02;
                obj = m19417V;
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c5146l0 = (C5146l0) this.f32915r;
        AbstractC4759u.m7881Y(obj);
        c5146l0.setValue(obj);
        return C0900B.f3255a;
    }
}
