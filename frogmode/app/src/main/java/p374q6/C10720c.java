package p374q6;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p304j$.util.DesugarTimeZone;
import p356o6.InterfaceC10357f;
import p356o6.InterfaceC10358g;

/* renamed from: q6.c */
/* loaded from: classes3.dex */
public final class C10720c implements InterfaceC10357f {

    /* renamed from: a */
    public static final SimpleDateFormat f45646a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f45646a = simpleDateFormat;
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
    }

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        ((InterfaceC10358g) obj2).mo16584b(f45646a.format((Date) obj));
    }
}
