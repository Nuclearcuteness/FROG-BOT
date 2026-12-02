package p146R0;

import android.os.Build;
import android.text.StaticLayout;

/* renamed from: R0.q */
/* loaded from: classes.dex */
public final class C3739q implements InterfaceC3745w {
    @Override // p146R0.InterfaceC3745w
    /* renamed from: a */
    public StaticLayout mo6962a(C3746x c3746x) {
        StaticLayout.Builder obtain;
        StaticLayout build;
        obtain = StaticLayout.Builder.obtain(c3746x.f13544a, 0, c3746x.f13545b, c3746x.f13546c, c3746x.f13547d);
        obtain.setTextDirection(c3746x.f13548e);
        obtain.setAlignment(c3746x.f13549f);
        obtain.setMaxLines(c3746x.f13550g);
        obtain.setEllipsize(c3746x.f13551h);
        obtain.setEllipsizedWidth(c3746x.f13552i);
        obtain.setLineSpacing(0.0f, 1.0f);
        obtain.setIncludePad(c3746x.f13554k);
        obtain.setBreakStrategy(c3746x.f13555l);
        obtain.setHyphenationFrequency(c3746x.f13558o);
        obtain.setIndents(null, null);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            AbstractC3740r.m6964a(obtain, c3746x.f13553j);
        }
        if (i8 >= 28) {
            AbstractC3741s.m6965a(obtain, true);
        }
        if (i8 >= 33) {
            AbstractC3742t.m6967b(obtain, c3746x.f13556m, c3746x.f13557n);
        }
        build = obtain.build();
        return build;
    }

    @Override // p146R0.InterfaceC3745w
    /* renamed from: b */
    public final boolean mo6963b(StaticLayout staticLayout) {
        int i8 = Build.VERSION.SDK_INT;
        return i8 >= 33 ? AbstractC3742t.m6966a(staticLayout) : i8 >= 28;
    }
}
