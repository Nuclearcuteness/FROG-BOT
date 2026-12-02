package p091K4;

import android.graphics.drawable.Drawable;
import java.util.List;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.InterfaceC0908g;
import p159S4.C4158j0;
import p184V4.C4949V;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p193W4.C5386p1;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p195W6.C5457x;
import p261e0.C6928a;
import p273f5.C7206H0;
import p273f5.C7295r1;
import p290h4.C7577h;
import p304j$.time.LocalDate;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p329l5.C9631E6;
import p329l5.C9647G4;
import p329l5.C9733Q0;
import p329l5.C9894h5;

/* renamed from: K4.w */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2657w implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f9507m;

    /* renamed from: n */
    public final /* synthetic */ Object f9508n;

    /* renamed from: o */
    public final /* synthetic */ Object f9509o;

    /* renamed from: p */
    public final /* synthetic */ Object f9510p;

    /* renamed from: q */
    public final /* synthetic */ Object f9511q;

    public /* synthetic */ C2657w(C5457x c5457x, C5456w c5456w, String str, LocalDate localDate) {
        this.f9507m = 17;
        this.f9510p = c5457x;
        this.f9509o = c5456w;
        this.f9508n = str;
        this.f9511q = localDate;
    }

    /* renamed from: f */
    private final Object m4886f(Object obj) {
        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C7206H0(5, (InterfaceC5122Z) this.f9508n), true, -1238310909), 3);
        C9203X2 c9203x2 = (C9203X2) this.f9510p;
        List list = c9203x2.f38790c;
        interfaceC0425y.mo988c(list.size(), null, new C7295r1(20, list, false), new C6928a(new C4158j0(list, (C9261d3) this.f9509o, c9203x2, 8), true, -1091073711));
        AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C7206H0(6, (InterfaceC5122Z) this.f9511q), true, 2050963258), 3);
        return C0900B.f3255a;
    }

    /* renamed from: g */
    private final Object m4887g(Object obj) {
        InterfaceC5042c interfaceC5042c;
        C7577h c7577h = (C7577h) obj;
        AbstractC5444k.m9028h(c7577h, "it");
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f9511q;
        Boolean bool = Boolean.FALSE;
        interfaceC5122Z.setValue(bool);
        ((InterfaceC5042c) this.f9510p).mo350c(bool);
        ((InterfaceC5040a) this.f9508n).mo15a();
        Drawable drawable = c7577h.f31296b.f45951a;
        if (drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0 && (interfaceC5042c = (InterfaceC5042c) this.f9509o) != null) {
            interfaceC5042c.mo350c(Float.valueOf(drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()));
        }
        return C0900B.f3255a;
    }

    /* renamed from: h */
    private final Object m4888h(Object obj) {
        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
        C9894h5 c9894h5 = new C9894h5(6);
        List list = (List) this.f9510p;
        interfaceC0425y.mo988c(list.size(), new C9631E6(c9894h5, 1, list), new C9647G4(11, list), new C6928a(new C4949V(list, (C9402s0) this.f9508n, (C9181U7) this.f9509o, (EnumC9062H4) this.f9511q, 5), true, -632812321));
        return C0900B.f3255a;
    }

    /* renamed from: j */
    private final Object m4889j(Object obj) {
        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
        C9894h5 c9894h5 = new C9894h5(12);
        List list = (List) this.f9510p;
        interfaceC0425y.mo988c(list.size(), new C9631E6(c9894h5, 12, list), new C9647G4(21, list), new C6928a(new C5386p1(5, (InterfaceC5042c) this.f9509o, list), true, -632812321));
        AbstractC0203L.m501b(interfaceC0425y, "clear", new C6928a(new C9733Q0((C9181U7) this.f9511q, (String) this.f9508n), true, -15509443), 2);
        return C0900B.f3255a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v14 k5.R3, still in use, count: 2, list:
          (r14v14 k5.R3) from 0x01f2: MOVE (r24v2 k5.R3) = (r14v14 k5.R3) (LINE:499)
          (r14v14 k5.R3) from 0x01ed: MOVE (r24v5 k5.R3) = (r14v14 k5.R3) (LINE:494)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* JADX WARN: Type inference failed for: r11v0, types: [E6.g, java.lang.Object] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final java.lang.Object mo350c(java.lang.Object r50) {
        /*
            Method dump skipped, instructions count: 3346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p091K4.C2657w.mo350c(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ C2657w(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f9507m = i8;
        this.f9510p = obj;
        this.f9508n = obj2;
        this.f9509o = obj3;
        this.f9511q = obj4;
    }

    public /* synthetic */ C2657w(String str, InterfaceC5122Z interfaceC5122Z, String str2, InterfaceC5122Z interfaceC5122Z2) {
        this.f9507m = 2;
        this.f9508n = str;
        this.f9510p = interfaceC5122Z;
        this.f9509o = str2;
        this.f9511q = interfaceC5122Z2;
    }

    public /* synthetic */ C2657w(String str, String str2, Integer num, InterfaceC0908g interfaceC0908g) {
        this.f9507m = 1;
        this.f9508n = str;
        this.f9509o = str2;
        this.f9510p = num;
        this.f9511q = interfaceC0908g;
    }

    public /* synthetic */ C2657w(List list, InterfaceC5042c interfaceC5042c, C9181U7 c9181u7, String str) {
        this.f9507m = 23;
        this.f9510p = list;
        this.f9509o = interfaceC5042c;
        this.f9511q = c9181u7;
        this.f9508n = str;
    }
}
