package p304j$.time.format;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.InterfaceC8490o;

/* renamed from: j$.time.format.a */
/* loaded from: classes2.dex */
public final class C8436a extends C8430C {

    /* renamed from: d */
    public final /* synthetic */ C8429B f36201d;

    public C8436a(C8429B c8429b) {
        this.f36201d = c8429b;
    }

    @Override // p304j$.time.format.C8430C
    /* renamed from: c */
    public final String mo14273c(InterfaceC8409k interfaceC8409k, InterfaceC8490o interfaceC8490o, long j8, TextStyle textStyle, Locale locale) {
        return this.f36201d.m14270a(j8, textStyle);
    }

    @Override // p304j$.time.format.C8430C
    /* renamed from: d */
    public final String mo14274d(InterfaceC8490o interfaceC8490o, long j8, TextStyle textStyle, Locale locale) {
        return this.f36201d.m14270a(j8, textStyle);
    }

    @Override // p304j$.time.format.C8430C
    /* renamed from: e */
    public final Iterator mo14275e(InterfaceC8409k interfaceC8409k, InterfaceC8490o interfaceC8490o, TextStyle textStyle, Locale locale) {
        List list = (List) this.f36201d.f36166b.get(textStyle);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    @Override // p304j$.time.format.C8430C
    /* renamed from: f */
    public final Iterator mo14276f(InterfaceC8490o interfaceC8490o, TextStyle textStyle, Locale locale) {
        List list = (List) this.f36201d.f36166b.get(textStyle);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
