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
/* renamed from: j$.time.chrono.I */
/* loaded from: classes2.dex */
public final class EnumC8398I implements InterfaceC8410l {

    /* renamed from: BE */
    public static final EnumC8398I f36106BE;
    public static final EnumC8398I BEFORE_BE;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8398I[] f36107a;

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final /* synthetic */ boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14058s(this, interfaceC8490o);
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

    public static EnumC8398I valueOf(String str) {
        return (EnumC8398I) Enum.valueOf(EnumC8398I.class, str);
    }

    public static EnumC8398I[] values() {
        return (EnumC8398I[]) f36107a.clone();
    }

    static {
        EnumC8398I enumC8398I = new EnumC8398I("BEFORE_BE", 0);
        BEFORE_BE = enumC8398I;
        EnumC8398I enumC8398I2 = new EnumC8398I("BE", 1);
        f36106BE = enumC8398I2;
        f36107a = new EnumC8398I[]{enumC8398I, enumC8398I2};
    }

    @Override // p304j$.time.chrono.InterfaceC8410l
    public final int getValue() {
        return ordinal();
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(getValue(), EnumC8476a.ERA);
    }
}
