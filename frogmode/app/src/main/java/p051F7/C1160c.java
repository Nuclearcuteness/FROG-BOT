package p051F7;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import p016B7.AbstractC0387c;

/* renamed from: F7.c */
/* loaded from: classes3.dex */
public final class C1160c extends ThreadLocal {

    /* renamed from: a */
    public final /* synthetic */ int f3963a;

    public /* synthetic */ C1160c(int i8) {
        this.f3963a = i8;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f3963a) {
            case 0:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(AbstractC0387c.f1318f);
                return simpleDateFormat;
            case 1:
                return Boolean.FALSE;
            case 2:
                return 0L;
            default:
                return new Random();
        }
    }
}
