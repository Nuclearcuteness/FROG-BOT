package p188W;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3424o0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p313j7.InterfaceC8951i;
import p322k7.InterfaceC9519i;
import p384s.C10812C;

/* renamed from: W.S0 */
/* loaded from: classes.dex */
public final class C5109S0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10812C f20635q;

    /* renamed from: r */
    public InterfaceC5042c f20636r;

    /* renamed from: s */
    public InterfaceC8951i f20637s;

    /* renamed from: t */
    public C3424o0 f20638t;

    /* renamed from: u */
    public Object f20639u;

    /* renamed from: v */
    public int f20640v;

    /* renamed from: w */
    public /* synthetic */ Object f20641w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5040a f20642x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5109S0(InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20642x = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C5109S0) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5109S0 c5109s0 = new C5109S0(this.f20642x, interfaceC2717d);
        c5109s0.f20641w = obj;
        return c5109s0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01bd A[LOOP:0: B:18:0x00df->B:23:0x01bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0166 A[EDGE_INSN: B:24:0x0166->B:25:0x0166 BREAK  A[LOOP:0: B:18:0x00df->B:23:0x01bd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0168 A[Catch: all -> 0x01a7, TRY_LEAVE, TryCatch #4 {all -> 0x01a7, blocks: (B:67:0x0121, B:21:0x0159, B:26:0x0168, B:33:0x0180, B:35:0x0189, B:72:0x012c, B:85:0x013c), top: B:66:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x01a1 -> B:10:0x01a2). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p188W.C5109S0.mo5p(java.lang.Object):java.lang.Object");
    }
}
