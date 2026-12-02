package p091K4;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.V0 */
/* loaded from: classes3.dex */
public final class C2285V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8262q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f8263r;

    /* renamed from: s */
    public final /* synthetic */ int f8264s;

    /* renamed from: t */
    public final /* synthetic */ boolean f8265t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2285V0(C2379c1 c2379c1, int i8, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8263r = c2379c1;
        this.f8264s = i8;
        this.f8265t = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2285V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2285V0(this.f8263r, this.f8264s, this.f8265t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r2.m4516k("mutation ($mediaId: Int) {\n  SaveMediaListEntry(mediaId: $mediaId, status: PLANNING) { id status }\n}", r12, true, r11) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00da, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (p091K4.C2379c1.m4510e(r2, r7, false, r11) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        if (p091K4.C2379c1.m4510e(r2, r7, true, r11) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d8, code lost:
    
        if (r2.m4516k("mutation ($id: Int) {\n  DeleteMediaListEntry(id: $id) { deleted }\n}", r12, true, r11) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0034, code lost:
    
        if (r12 == r0) goto L57;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8262q;
        C2379c1 c2379c1 = this.f8263r;
        int i9 = this.f8264s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f8262q = 1;
            obj = C2379c1.m4508c(c2379c1, i9, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2 && i8 != 3 && i8 != 4 && i8 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C2602s0 c2602s0 = (C2602s0) obj;
        boolean z8 = this.f8265t;
        if (!z8 || c2602s0 != null) {
            if (z8) {
                if (AbstractC5444k.m9023c(c2602s0 != null ? c2602s0.f9351b : null, "PLANNING") && c2602s0.f9352c) {
                    this.f8262q = 3;
                }
            }
            if (!z8) {
                if (AbstractC5444k.m9023c(c2602s0 != null ? c2602s0.f9351b : null, "PLANNING") && !c2602s0.f9352c && !c2602s0.f9353d.isEmpty()) {
                    this.f8262q = 4;
                }
            }
            if (!z8) {
                if (AbstractC5444k.m9023c(c2602s0 != null ? c2602s0.f9351b : null, "PLANNING") && c2602s0.f9353d.isEmpty()) {
                    C11837A c11837a = new C11837A();
                    AbstractC10108l.m16138q0(c11837a, "id", new Integer(c2602s0.f9350a));
                    C11869z m19033a = c11837a.m19033a();
                    this.f8262q = 5;
                    Set set = C2379c1.f8572o;
                }
            }
            return C0900B.f3255a;
        }
        C11837A c11837a2 = new C11837A();
        AbstractC10108l.m16138q0(c11837a2, "mediaId", new Integer(i9));
        C11869z m19033a2 = c11837a2.m19033a();
        this.f8262q = 2;
        Set set2 = C2379c1.f8572o;
    }
}
