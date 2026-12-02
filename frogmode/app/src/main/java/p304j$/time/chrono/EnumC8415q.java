package p304j$.time.chrono;

import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8426e;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.Temporal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.chrono.q */
/* loaded from: classes2.dex */
public final class EnumC8415q implements InterfaceC8410l {

    /* renamed from: AH */
    public static final EnumC8415q f36140AH;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8415q[] f36141a;

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final /* synthetic */ boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14058s(this, interfaceC8490o);
    }

    @Override // p304j$.time.chrono.InterfaceC8410l
    public final int getValue() {
        return 1;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final /* synthetic */ int mo14079q(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14053n(this, (EnumC8476a) interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final /* synthetic */ Object mo14081w(C8426e c8426e) {
        return AbstractC8385a.m14063x(this, c8426e);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final /* synthetic */ long mo14082x(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14055p(this, interfaceC8490o);
    }

    public static EnumC8415q valueOf(String str) {
        return (EnumC8415q) Enum.valueOf(EnumC8415q.class, str);
    }

    public static EnumC8415q[] values() {
        return (EnumC8415q[]) f36141a.clone();
    }

    static {
        EnumC8415q enumC8415q = new EnumC8415q("AH", 0);
        f36140AH = enumC8415q;
        f36141a = new EnumC8415q[]{enumC8415q};
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.ERA) {
            return C8494s.m14366f(1L, 1L);
        }
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(1, EnumC8476a.ERA);
    }
}
