package p395t2;

import android.app.job.JobInfo;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import java.util.List;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p300i5.C8213r2;
import p304j$.util.Objects;
import p418w2.C11722b;
import p418w2.C11723c;

/* renamed from: t2.r */
/* loaded from: classes3.dex */
public final class C10995r implements InterfaceC10987j {

    /* renamed from: a */
    public final Context f46729a;

    /* renamed from: b */
    public final C10989l f46730b;

    /* renamed from: c */
    public final boolean f46731c;

    /* renamed from: d */
    public final C11722b f46732d;

    /* renamed from: e */
    public final Class f46733e;

    /* renamed from: f */
    public AbstractServiceC10996s f46734f;

    /* renamed from: g */
    public C11723c f46735g;

    public C10995r(Context context, C10989l c10989l, boolean z8, C11722b c11722b, Class cls) {
        this.f46729a = context;
        this.f46730b = c10989l;
        this.f46731c = z8;
        this.f46732d = c11722b;
        this.f46733e = cls;
        c10989l.f46703e.add(this);
        m17975i();
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: a */
    public final void mo6233a() {
        m17975i();
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: b */
    public final void mo6234b(C10989l c10989l, C10979b c10979b, Exception exc) {
        C8213r2 c8213r2;
        AbstractServiceC10996s abstractServiceC10996s = this.f46734f;
        if (abstractServiceC10996s != null && (c8213r2 = abstractServiceC10996s.f46737m) != null) {
            int i8 = c10979b.f46638b;
            if (i8 == 2 || i8 == 5 || i8 == 7) {
                c8213r2.f35177b = true;
                c8213r2.m13792a();
            } else if (c8213r2.f35178c) {
                c8213r2.m13792a();
            }
        }
        AbstractServiceC10996s abstractServiceC10996s2 = this.f46734f;
        if (abstractServiceC10996s2 == null || abstractServiceC10996s2.f46745u) {
            int i9 = c10979b.f46638b;
            if (i9 == 2 || i9 == 5 || i9 == 7) {
                AbstractC5622e.m9364k("DownloadService", "DownloadService wasn't running. Restarting.");
                m17974h();
            }
        }
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: c */
    public final void mo6235c(C10989l c10989l) {
        AbstractServiceC10996s abstractServiceC10996s = this.f46734f;
        if (abstractServiceC10996s != null) {
            AbstractServiceC10996s.m17976a(abstractServiceC10996s, c10989l.f46711m);
        }
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: d */
    public final void mo6236d() {
        AbstractServiceC10996s abstractServiceC10996s = this.f46734f;
        if (abstractServiceC10996s != null) {
            abstractServiceC10996s.m17980b();
        }
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: e */
    public final void mo6237e(C10989l c10989l, C10979b c10979b) {
        C8213r2 c8213r2;
        AbstractServiceC10996s abstractServiceC10996s = this.f46734f;
        if (abstractServiceC10996s == null || (c8213r2 = abstractServiceC10996s.f46737m) == null || !c8213r2.f35178c) {
            return;
        }
        c8213r2.m13792a();
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: f */
    public final void mo6238f(C10989l c10989l, boolean z8) {
        if (z8 || c10989l.f46707i) {
            return;
        }
        AbstractServiceC10996s abstractServiceC10996s = this.f46734f;
        if (abstractServiceC10996s == null || abstractServiceC10996s.f46745u) {
            List list = c10989l.f46711m;
            for (int i8 = 0; i8 < list.size(); i8++) {
                if (((C10979b) list.get(i8)).f46638b == 0) {
                    m17974h();
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    public final void m17973g() {
        C11723c c11723c = new C11723c(0);
        if (Objects.equals(this.f46735g, c11723c)) {
            return;
        }
        C11722b c11722b = this.f46732d;
        c11722b.f49589c.cancel(c11722b.f49587a);
        this.f46735g = c11723c;
    }

    /* renamed from: h */
    public final void m17974h() {
        Class cls = this.f46733e;
        boolean z8 = this.f46731c;
        Context context = this.f46729a;
        if (!z8) {
            try {
                context.startService(new Intent(context, (Class<?>) cls).setAction("androidx.media3.exoplayer.downloadService.action.INIT"));
                return;
            } catch (IllegalStateException unused) {
                AbstractC5622e.m9364k("DownloadService", "Failed to restart (process is idle)");
                return;
            }
        }
        try {
            Intent action = new Intent(context, (Class<?>) cls).setAction("androidx.media3.exoplayer.downloadService.action.RESTART");
            String str = AbstractC5617G.f22445a;
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(action);
            } else {
                context.startService(action);
            }
        } catch (IllegalStateException unused2) {
            AbstractC5622e.m9364k("DownloadService", "Failed to restart (foreground launch restriction)");
        }
    }

    /* renamed from: i */
    public final boolean m17975i() {
        C10989l c10989l = this.f46730b;
        boolean z8 = c10989l.f46710l;
        C11722b c11722b = this.f46732d;
        if (c11722b == null) {
            return !z8;
        }
        if (!z8) {
            m17973g();
            return true;
        }
        C11723c c11723c = (C11723c) c10989l.f46712n.f4621d;
        int i8 = C11722b.f49586d;
        int i9 = c11723c.f49590m;
        int i10 = i9 & i8;
        if (!(i10 == i9 ? c11723c : new C11723c(i10)).equals(c11723c)) {
            m17973g();
            return false;
        }
        if (Objects.equals(this.f46735g, c11723c)) {
            return true;
        }
        String packageName = this.f46729a.getPackageName();
        int i11 = c11723c.f49590m;
        int i12 = i8 & i11;
        C11723c c11723c2 = i12 == i11 ? c11723c : new C11723c(i12);
        if (!c11723c2.equals(c11723c)) {
            AbstractC5622e.m9364k("PlatformScheduler", "Ignoring unsupported requirements: " + (c11723c2.f49590m ^ i11));
        }
        JobInfo.Builder builder = new JobInfo.Builder(c11722b.f49587a, c11722b.f49588b);
        if ((i11 & 2) != 0) {
            builder.setRequiredNetworkType(2);
        } else if ((i11 & 1) != 0) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle((i11 & 4) != 0);
        builder.setRequiresCharging((i11 & 8) != 0);
        if (Build.VERSION.SDK_INT >= 26 && (i11 & 16) != 0) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", "androidx.media3.exoplayer.downloadService.action.RESTART");
        persistableBundle.putString("service_package", packageName);
        persistableBundle.putInt("requirements", i11);
        builder.setExtras(persistableBundle);
        if (c11722b.f49589c.schedule(builder.build()) == 1) {
            this.f46735g = c11723c;
            return true;
        }
        AbstractC5622e.m9364k("DownloadService", "Failed to schedule restart");
        m17973g();
        return false;
    }
}
