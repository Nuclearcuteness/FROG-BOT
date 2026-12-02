package p300i5;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.anilili.MainActivity;
import com.anilili.playback.EpisodeDownloadService;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.List;
import p050F6.C1144m;
import p125O4.AbstractC3265D2;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p335m2.RunnableC10124e;
import p395t2.AbstractServiceC10996s;
import p395t2.C10979b;
import p395t2.C10989l;
import p395t2.C10990m;
import p395t2.C10995r;

/* renamed from: i5.r2 */
/* loaded from: classes3.dex */
public final class C8213r2 {

    /* renamed from: a */
    public final /* synthetic */ int f35176a;

    /* renamed from: b */
    public boolean f35177b;

    /* renamed from: c */
    public boolean f35178c;

    /* renamed from: d */
    public Object f35179d;

    /* renamed from: e */
    public Object f35180e;

    public C8213r2(int i8) {
        this.f35176a = i8;
        switch (i8) {
            case 1:
                break;
            default:
                this.f35179d = new C1144m();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0138  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m13792a() {
        long j8;
        int i8;
        String m5827s;
        int i9;
        boolean z8;
        boolean z9;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        float f8;
        int i13 = 1;
        C10995r c10995r = ((AbstractServiceC10996s) this.f35180e).f46741q;
        c10995r.getClass();
        C10989l c10989l = c10995r.f46730b;
        List list = c10989l.f46711m;
        int i14 = c10989l.f46709k;
        EpisodeDownloadService episodeDownloadService = (EpisodeDownloadService) ((AbstractServiceC10996s) this.f35180e);
        episodeDownloadService.getClass();
        AbstractC5444k.m9028h(list, "downloads");
        C10990m c10990m = (C10990m) episodeDownloadService.f26550B.getValue();
        Intent intent = new Intent(episodeDownloadService, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        intent.putExtra("com.miruronative.extra.ROUTE", "downloads");
        PendingIntent activity = PendingIntent.getActivity(episodeDownloadService, 7202, intent, 201326592);
        AbstractC5444k.m9027g(activity, "getActivity(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C10979b) obj).f46638b == 2) {
                arrayList.add(obj);
            }
        }
        long j9 = 0;
        if (!arrayList.isEmpty()) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i15 = 0;
                while (i15 < size) {
                    Object obj2 = arrayList.get(i15);
                    i15++;
                    if (((C10979b) obj2).f46641e <= 0) {
                    }
                }
            }
            int size2 = arrayList.size();
            long j10 = 0;
            int i16 = 0;
            while (i16 < size2) {
                Object obj3 = arrayList.get(i16);
                i16++;
                j10 += ((C10979b) obj3).f46644h.f46714a;
                j9 = j9;
            }
            j8 = j9;
            int size3 = arrayList.size();
            int i17 = 0;
            while (i17 < size3) {
                Object obj4 = arrayList.get(i17);
                i17 += i13;
                j9 += ((C10979b) obj4).f46641e;
                i14 = i14;
                i13 = 1;
            }
            i8 = i14;
            m5827s = AbstractC3265D2.m5827s(j10, Long.valueOf(j9));
            c10990m.getClass();
            float f9 = 0.0f;
            z8 = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            int i18 = 0;
            boolean z15 = true;
            for (i9 = 0; i9 < list.size(); i9++) {
                C10979b c10979b = (C10979b) list.get(i9);
                int i19 = c10979b.f46638b;
                if (i19 != 0) {
                    float f10 = f9;
                    if (i19 != 2) {
                        if (i19 == 5) {
                            f9 = f10;
                            z14 = true;
                        } else if (i19 != 7) {
                            f9 = f10;
                        }
                    }
                    float f11 = c10979b.f46644h.f46715b;
                    if (f11 != -1.0f) {
                        f8 = f10 + f11;
                        z15 = false;
                    } else {
                        f8 = f10;
                    }
                    float f12 = f8;
                    z13 |= c10979b.f46644h.f46714a > j8;
                    i18++;
                    f9 = f12;
                    z8 = true;
                } else {
                    z12 = true;
                }
            }
            float f13 = f9;
            if (!z8) {
                z9 = true;
                i10 = R.string.exo_download_downloading;
            } else if (!z12 || i8 == 0) {
                if (z14) {
                    z9 = true;
                    i10 = R.string.exo_download_removing;
                } else {
                    z9 = true;
                    i10 = 0;
                }
            } else if ((i8 & 2) != 0) {
                z9 = false;
                i10 = R.string.exo_download_paused_for_wifi;
            } else if ((i8 & 1) != 0) {
                z9 = false;
                i10 = R.string.exo_download_paused_for_network;
            } else {
                z9 = false;
                i10 = R.string.exo_download_paused;
            }
            if (z9) {
                i11 = 0;
                i12 = 0;
                z10 = false;
            } else if (z8) {
                i12 = (int) (f13 / i18);
                z10 = z15 && z13;
                i11 = 100;
            } else {
                i11 = 100;
                i12 = 0;
                z10 = true;
            }
            Notification m17970c = c10990m.m17970c(episodeDownloadService, activity, m5827s, i10, i11, i12, z10, true, false);
            AbstractC5444k.m9027g(m17970c, "buildProgressNotification(...)");
            if (this.f35178c) {
                AbstractServiceC10996s abstractServiceC10996s = (AbstractServiceC10996s) this.f35180e;
                String str = AbstractC5617G.f22445a;
                if (Build.VERSION.SDK_INT >= 29) {
                    z11 = true;
                    AbstractC5622e.m9362i(abstractServiceC10996s, 7201, m17970c, 1, "dataSync");
                } else {
                    z11 = true;
                    abstractServiceC10996s.startForeground(7201, m17970c);
                }
                this.f35178c = z11;
            } else {
                ((NotificationManager) ((AbstractServiceC10996s) this.f35180e).getSystemService("notification")).notify(7201, m17970c);
            }
            if (this.f35177b) {
                return;
            }
            ((Handler) this.f35179d).removeCallbacksAndMessages(null);
            ((Handler) this.f35179d).postDelayed(new RunnableC10124e(6, this), 3000L);
            return;
        }
        i8 = i14;
        j8 = 0;
        m5827s = null;
        c10990m.getClass();
        float f92 = 0.0f;
        z8 = false;
        boolean z122 = false;
        boolean z132 = false;
        boolean z142 = false;
        int i182 = 0;
        boolean z152 = true;
        while (i9 < list.size()) {
        }
        float f132 = f92;
        if (!z8) {
        }
        if (z9) {
        }
        Notification m17970c2 = c10990m.m17970c(episodeDownloadService, activity, m5827s, i10, i11, i12, z10, true, false);
        AbstractC5444k.m9027g(m17970c2, "buildProgressNotification(...)");
        if (this.f35178c) {
        }
        if (this.f35177b) {
        }
    }

    public String toString() {
        switch (this.f35176a) {
            case 3:
                StringBuilder m8452w = AbstractC5147m.m8452w("CodecInfo{type=", (this.f35177b ? "Video" : "Audio").concat(this.f35178c ? "Decoder" : "Encoder"), ", configurationFormat=");
                m8452w.append((String) this.f35179d);
                m8452w.append(", name=");
                return AbstractC5147m.m8447r(m8452w, (String) this.f35180e, '}');
            default:
                return super.toString();
        }
    }

    public C8213r2(String str, String str2, boolean z8, boolean z9) {
        this.f35176a = 3;
        this.f35179d = str;
        this.f35177b = z8;
        this.f35178c = z9;
        this.f35180e = str2;
    }

    public C8213r2(AbstractServiceC10996s abstractServiceC10996s) {
        this.f35176a = 2;
        this.f35180e = abstractServiceC10996s;
        this.f35179d = new Handler(Looper.getMainLooper());
    }
}
