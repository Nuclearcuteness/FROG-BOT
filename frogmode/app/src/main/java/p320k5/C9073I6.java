package p320k5;

import androidx.work.WorkerParameters;
import com.frogmode.skeleton.OfflineMediaWorker;
import java.io.File;
import java.io.Serializable;
import java.util.Iterator;
import java.util.UUID;
import p041E6.C0900B;
import p041E6.C0911j;
import p047F3.ExecutorC1083v;
import p091K4.C2492k2;
import p093K6.InterfaceC2717d;
import p111M6.AbstractC3103i;
import p129P.AbstractC3489c;
import p166T3.C4486B;
import p166T3.C4508i;
import p186V6.InterfaceC5044e;
import p195W6.C5455v;
import p256d4.C6851r;
import p293h7.InterfaceC7631D;

/* renamed from: k5.I6 */
/* loaded from: classes3.dex */
public final class C9073I6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public Object f38019A;

    /* renamed from: B */
    public File f38020B;

    /* renamed from: C */
    public int f38021C;

    /* renamed from: D */
    public int f38022D;

    /* renamed from: E */
    public /* synthetic */ Object f38023E;

    /* renamed from: F */
    public final /* synthetic */ OfflineMediaWorker f38024F;

    /* renamed from: q */
    public Object f38025q;

    /* renamed from: r */
    public File f38026r;

    /* renamed from: s */
    public Serializable f38027s;

    /* renamed from: t */
    public Object f38028t;

    /* renamed from: u */
    public Object f38029u;

    /* renamed from: v */
    public Object f38030v;

    /* renamed from: w */
    public C5455v f38031w;

    /* renamed from: x */
    public OfflineMediaWorker f38032x;

    /* renamed from: y */
    public Iterator f38033y;

    /* renamed from: z */
    public C9162S6 f38034z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9073I6(OfflineMediaWorker offlineMediaWorker, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38024F = offlineMediaWorker;
    }

    /* renamed from: s */
    public static final void m15218s(OfflineMediaWorker offlineMediaWorker, int i8, C9462y6 c9462y6, int i9) {
        C0911j[] c0911jArr = {new C0911j("percent", Integer.valueOf(((i8 * 100) + i9) / c9462y6.f39951e.size())), new C0911j("title", c9462y6.f39948b.f38352c)};
        C4486B c4486b = new C4486B();
        for (int i10 = 0; i10 < 2; i10++) {
            C0911j c0911j = c0911jArr[i10];
            c4486b.m7543b(c0911j.f3269n, (String) c0911j.f3268m);
        }
        C4508i m7542a = c4486b.m7542a();
        WorkerParameters workerParameters = offlineMediaWorker.f17473b;
        C6851r c6851r = workerParameters.f25396h;
        UUID uuid = workerParameters.f25389a;
        AbstractC3489c.m6436P((ExecutorC1083v) c6851r.f27404b.f26249a, "updateProgress", new C2492k2(c6851r, uuid, m7542a, 17));
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9073I6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9073I6 c9073i6 = new C9073I6(this.f38024F, interfaceC2717d);
        c9073i6.f38023E = obj;
        return c9073i6;
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0119: MOVE (r5 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]) (LINE:282), block:B:584:0x0118 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01a1: MOVE (r5 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]) (LINE:418), block:B:591:0x019e */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01ab: MOVE (r5 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]) (LINE:428), block:B:589:0x01aa */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x011b: MOVE (r6 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]) (LINE:284), block:B:584:0x0118 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x01a3: MOVE (r6 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]) (LINE:420), block:B:591:0x019e */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x01ad: MOVE (r6 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]) (LINE:430), block:B:589:0x01aa */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x01a5: MOVE (r11 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]) (LINE:422), block:B:591:0x019e */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0282: MOVE (r11 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:643), block:B:597:0x0282 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x028a: MOVE (r11 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:651), block:B:595:0x0286 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x028e: MOVE (r11 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:655), block:B:593:0x028e */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x07c1 -> B:23:0x08b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x08a6 -> B:23:0x08b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:231:0x09a0 -> B:30:0x09ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:297:0x05dc -> B:20:0x05e0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x06c6 -> B:23:0x08b6). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final java.lang.Object mo5p(java.lang.Object r45) {
        /*
            Method dump skipped, instructions count: 3022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p320k5.C9073I6.mo5p(java.lang.Object):java.lang.Object");
    }
}
