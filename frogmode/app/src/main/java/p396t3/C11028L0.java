package p396t3;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.session.AbstractC6055s;
import android.support.v4.media.session.C6062z;
import android.support.v4.media.session.HandlerC6053q;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.chromium.net.UrlRequest;
import p003A2.C0044M;
import p003A2.C0064d0;
import p003A2.C0087p;
import p029D2.C0565f;
import p172U1.AbstractC4686f0;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4672X;
import p172U1.C4676a0;
import p172U1.C4707q;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5640w;
import p279g2.C7472y;
import p279g2.RunnableC7427b0;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8323W;
import p301i6.C8316O;
import p301i6.C8354n0;
import p320k5.C9013C0;
import p349o.AbstractC10303E;
import p403u3.C11262H;
import p403u3.C11263I;
import p403u3.C11266L;
import p403u3.C11269O;
import p403u3.C11272S;
import p403u3.C11274U;
import p403u3.C11277X;
import p403u3.C11281a0;
import p403u3.C11283b0;
import p442z0.AbstractC12295c;

/* renamed from: t3.L0 */
/* loaded from: classes3.dex */
public final class C11028L0 extends AbstractC6055s {

    /* renamed from: y */
    public static final int f46871y;

    /* renamed from: g */
    public final C0064d0 f46872g;

    /* renamed from: h */
    public final C11008B0 f46873h;

    /* renamed from: i */
    public final C11277X f46874i;

    /* renamed from: j */
    public final C9013C0 f46875j;

    /* renamed from: k */
    public final HandlerC6053q f46876k;

    /* renamed from: l */
    public final C11272S f46877l;

    /* renamed from: m */
    public final C5640w f46878m;

    /* renamed from: n */
    public final ComponentName f46879n;

    /* renamed from: o */
    public C11022I0 f46880o;

    /* renamed from: p */
    public final boolean f46881p;

    /* renamed from: q */
    public volatile long f46882q;

    /* renamed from: r */
    public C9013C0 f46883r;

    /* renamed from: s */
    public int f46884s;

    /* renamed from: t */
    public final Bundle f46885t;

    /* renamed from: u */
    public AbstractC8318Q f46886u;

    /* renamed from: v */
    public AbstractC8318Q f46887v;

    /* renamed from: w */
    public C11115t1 f46888w;

    /* renamed from: x */
    public C4676a0 f46889x;

    static {
        f46871y = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r7.equals(r3) == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11028L0(C11008B0 c11008b0, Uri uri, Handler handler, Bundle bundle, boolean z8, C8354n0 c8354n0, C8354n0 c8354n02, C11115t1 c11115t1, C4676a0 c4676a0, Bundle bundle2) {
        super(1);
        ComponentName componentName;
        ComponentName m18021X;
        PendingIntent foregroundService;
        boolean z9 = true;
        this.f46873h = c11008b0;
        this.f46881p = z8;
        this.f46886u = c8354n0;
        this.f46887v = c8354n02;
        this.f46888w = c11115t1;
        this.f46889x = c4676a0;
        this.f46885t = new Bundle(bundle2);
        AbstractServiceC11034O0 abstractServiceC11034O0 = c11008b0.f46793f;
        this.f46874i = C11277X.m18523a(abstractServiceC11034O0);
        C9013C0 c9013c0 = new C9013C0();
        c9013c0.f37737q = this;
        c9013c0.f37734n = C4665P.f18163K;
        c9013c0.f37735o = "";
        c9013c0.f37733m = -9223372036854775807L;
        this.f46875j = c9013c0;
        C0064d0 c0064d0 = new C0064d0(c11008b0);
        this.f46872g = c0064d0;
        this.f46882q = 300000L;
        this.f46876k = new HandlerC6053q(c11008b0.f46799l.getLooper(), c0064d0);
        if (!c8354n02.isEmpty()) {
            m18028b0();
        }
        PackageManager packageManager = abstractServiceC11034O0.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(abstractServiceC11034O0.getPackageName());
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!queryBroadcastReceivers.isEmpty()) {
                throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size());
            }
            componentName = null;
        }
        this.f46879n = componentName;
        if (componentName == null || Build.VERSION.SDK_INT < 31) {
            m18021X = m18021X(abstractServiceC11034O0, "androidx.media3.session.MediaLibraryService");
            m18021X = m18021X == null ? m18021X(abstractServiceC11034O0, "androidx.media3.session.MediaSessionService") : m18021X;
            if (m18021X != null) {
            }
        } else {
            m18021X = componentName;
        }
        z9 = false;
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (m18021X == null) {
            C5640w c5640w = new C5640w(4, this);
            this.f46878m = c5640w;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            String scheme = uri.getScheme();
            String str = AbstractC5617G.f22445a;
            intentFilter.addDataScheme(scheme);
            if (Build.VERSION.SDK_INT < 33) {
                abstractServiceC11034O0.registerReceiver(c5640w, intentFilter);
            } else {
                abstractServiceC11034O0.registerReceiver(c5640w, intentFilter, 4);
            }
            intent2.setPackage(abstractServiceC11034O0.getPackageName());
            foregroundService = PendingIntent.getBroadcast(abstractServiceC11034O0, 0, intent2, f46871y);
            m18021X = new ComponentName(abstractServiceC11034O0, abstractServiceC11034O0.getClass());
        } else {
            intent2.setComponent(m18021X);
            foregroundService = z9 ? Build.VERSION.SDK_INT >= 26 ? PendingIntent.getForegroundService(abstractServiceC11034O0, 0, intent2, f46871y) : PendingIntent.getService(abstractServiceC11034O0, 0, intent2, f46871y) : PendingIntent.getBroadcast(abstractServiceC11034O0, 0, intent2, f46871y);
            this.f46878m = null;
        }
        String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", c11008b0.f46796i});
        int i8 = Build.VERSION.SDK_INT;
        C11272S c11272s = new C11272S(abstractServiceC11034O0, join, i8 >= 31 ? null : m18021X, i8 < 31 ? foregroundService : null, bundle);
        this.f46877l = c11272s;
        if (i8 >= 31 && componentName != null) {
            try {
                MediaSession mediaSession = ((C11266L) c11272s.f47926n).f47904a;
                mediaSession.getClass();
                mediaSession.setMediaButtonBroadcastReceiver(componentName);
            } catch (IllegalArgumentException e3) {
                if (!Build.MANUFACTURER.equals("motorola")) {
                    throw e3;
                }
                AbstractC5622e.m9358e("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e3);
            }
        }
        PendingIntent pendingIntent = c11008b0.f46808u;
        if (pendingIntent != null) {
            ((C11266L) this.f46877l.f47926n).f47904a.setSessionActivity(pendingIntent);
        }
        this.f46877l.m18512S(this, handler);
    }

    /* renamed from: R */
    public static void m18018R(C11272S c11272s, ArrayList arrayList) {
        int i8 = 0;
        if (arrayList != null) {
            c11272s.getClass();
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList.get(i9);
                i9++;
                C11269O c11269o = (C11269O) obj;
                boolean contains = hashSet.contains(Long.valueOf(c11269o.f47918n));
                long j8 = c11269o.f47918n;
                if (contains) {
                    Log.e("MediaSessionCompat", AbstractC10303E.m16468v(j8, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j8));
            }
        }
        C11266L c11266l = (C11266L) c11272s.f47926n;
        c11266l.f47911h = arrayList;
        MediaSession mediaSession = c11266l.f47904a;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            C11269O c11269o2 = (C11269O) obj2;
            MediaSession.QueueItem queueItem = c11269o2.f47919o;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(c11269o2.f47917m.m18479b(), c11269o2.f47918n);
                c11269o2.f47919o = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    /* renamed from: S */
    public static void m18019S(C11272S c11272s, C11263I c11263i) {
        C11266L c11266l = (C11266L) c11272s.f47926n;
        c11266l.f47912i = c11263i;
        if (c11263i.f47901n == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            Bundle bundle = c11263i.f47900m;
            for (String str : bundle.keySet()) {
                Integer num = (Integer) C11263I.f47898o.get(str);
                if (num == null) {
                    num = -1;
                }
                int intValue = num.intValue();
                if (intValue == 0) {
                    builder.putLong(str, bundle.getLong(str));
                } else if (intValue == 1) {
                    builder.putText(str, bundle.getString(str));
                } else if (intValue == 2) {
                    builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                } else if (intValue != 3) {
                    Object obj = bundle.get(str);
                    if (obj == null || (obj instanceof CharSequence)) {
                        builder.putText(str, (CharSequence) obj);
                    } else if (obj instanceof Long) {
                        builder.putLong(str, ((Long) obj).longValue());
                    }
                } else {
                    builder.putRating(str, (Rating) bundle.getParcelable(str));
                }
            }
            c11263i.f47901n = builder.build();
        }
        c11266l.f47904a.setMetadata(c11263i.f47901n);
    }

    /* renamed from: T */
    public static C4662M m18020T(String str, Uri uri, String str2, Bundle bundle) {
        C4644B c4644b = new C4644B();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        List list = Collections.EMPTY_LIST;
        C8354n0 c8354n02 = C8354n0.f35980q;
        C4652F c4652f = new C4652F();
        C4658I c4658i = C4658I.f18085d;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        C6062z c6062z = new C6062z(14, false);
        c6062z.f24121n = uri;
        c6062z.f24122o = str2;
        c6062z.f24123p = bundle;
        return new C4662M(str3, new C4648D(c4644b), null, new C4654G(c4652f), C4665P.f18163K, new C4658I(c6062z));
    }

    /* renamed from: X */
    public static ComponentName m18021X(AbstractServiceC11034O0 abstractServiceC11034O0, String str) {
        PackageManager packageManager = abstractServiceC11034O0.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(abstractServiceC11034O0.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: C */
    public final void mo10031C(float f8) {
        if (f8 <= 0.0f) {
            return;
        }
        m18023V(13, new C11021I(f8, 2, this), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: D */
    public final void mo10032D(C11283b0 c11283b0) {
        mo10033E(c11283b0);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: E */
    public final void mo10033E(C11283b0 c11283b0) {
        AbstractC4686f0 m18355o = AbstractC11107r.m18355o(c11283b0);
        if (m18355o != null) {
            m18024W(null, 40010, new C0087p(this, 22, m18355o), ((C11266L) this.f46877l.f47926n).mo18489c());
            return;
        }
        AbstractC5622e.m9364k("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + c11283b0);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: F */
    public final void mo10034F(int i8) {
        m18023V(15, new C11018G0(this, i8, 0), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: G */
    public final void mo10035G(int i8) {
        m18023V(14, new C11018G0(this, i8, 1), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: H */
    public final void mo3165H() {
        boolean mo5680Q0 = this.f46873h.f46807t.mo5680Q0(9);
        C11272S c11272s = this.f46877l;
        if (mo5680Q0) {
            m18023V(9, new C11012D0(this, 7), ((C11266L) c11272s.f47926n).mo18489c(), true);
        } else {
            m18023V(8, new C11012D0(this, 8), ((C11266L) c11272s.f47926n).mo18489c(), true);
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: K */
    public final void mo3166K() {
        boolean mo5680Q0 = this.f46873h.f46807t.mo5680Q0(7);
        C11272S c11272s = this.f46877l;
        if (mo5680Q0) {
            m18023V(7, new C11012D0(this, 2), ((C11266L) c11272s.f47926n).mo18489c(), true);
        } else {
            m18023V(6, new C11012D0(this, 3), ((C11266L) c11272s.f47926n).mo18489c(), true);
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: N */
    public final void mo10036N(long j8) {
        if (j8 < 0) {
            return;
        }
        m18023V(10, new C11014E0(this, j8, 0), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: O */
    public final void mo10037O() {
        m18023V(3, new C11012D0(this, 6), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0189, code lost:
    
        if (r13.f47316a.contains(r11) == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0195, code lost:
    
        r13 = r10.f47023c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0197, code lost:
    
        if (r13 == 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0199, code lost:
    
        r29 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x019e, code lost:
    
        r7 = r10.f47025e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a0, code lost:
    
        if (r7 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01a2, code lost:
    
        r30 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01aa, code lost:
    
        r2 = r11.f47304c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01ac, code lost:
    
        if (r29 != false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ae, code lost:
    
        if (r30 == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01b6, code lost:
    
        if (r29 == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01b8, code lost:
    
        r2.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01bd, code lost:
    
        if (r30 == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01bf, code lost:
    
        r7.getClass();
        r2.putString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT", r7.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01cb, code lost:
    
        r0 = r11.f47303b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01d1, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01d3, code lost:
    
        r7 = r10.f47026f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01d9, code lost:
    
        if (android.text.TextUtils.isEmpty(r7) != false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01db, code lost:
    
        r10 = r10.f47024d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01dd, code lost:
    
        if (r10 == 0) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01df, code lost:
    
        r1.add(new p403u3.C11279Z(r0, r7, r10, r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01ef, code lost:
    
        throw new java.lang.IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01f7, code lost:
    
        throw new java.lang.IllegalArgumentException("You must specify a name to build a CustomAction");
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01ff, code lost:
    
        throw new java.lang.IllegalArgumentException("You must specify an action to build a CustomAction");
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01b0, code lost:
    
        r2 = new android.os.Bundle(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01a7, code lost:
    
        r30 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x019c, code lost:
    
        r29 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0193, code lost:
    
        if (r12.m7755a(r13) != false) goto L119;
     */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C11281a0 m18022U(C11100o1 c11100o1) {
        int i8;
        int i9;
        long j8;
        String str;
        int i10;
        int i11;
        long j9;
        C11028L0 c11028l0 = this;
        C4672X mo5724n = c11100o1.mo5724n();
        boolean z8 = c11100o1.mo5680Q0(16) && !c11100o1.mo5690V0();
        boolean z9 = mo5724n != null || AbstractC5617G.m9297h0(c11100o1, c11028l0.f46881p);
        if (mo5724n != null) {
            i9 = 7;
        } else {
            AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
            if (c11100o1.mo5724n() != null) {
                i8 = 7;
            } else {
                int mo5700b = c11100o1.mo5700b();
                if (mo5700b == 1) {
                    i8 = 0;
                } else if (mo5700b == 2) {
                    if (!z9) {
                        i8 = 6;
                    }
                    i8 = 2;
                } else if (mo5700b == 3) {
                    if (!z9) {
                        i8 = 3;
                    }
                    i8 = 2;
                } else {
                    if (mo5700b != 4) {
                        throw new IllegalArgumentException(AbstractC10303E.m16467u(mo5700b, "Unrecognized State: "));
                    }
                    i8 = 1;
                }
            }
            i9 = i8;
        }
        C4676a0 m18295j = AbstractC11085j1.m18295j(c11028l0.f46889x, c11100o1.mo6092B());
        long j10 = 128;
        for (int i12 = 0; i12 < m18295j.f18287a.f18446a.size(); i12++) {
            int m7799b = m18295j.f18287a.m7799b(i12);
            if (m7799b == 1) {
                j9 = z9 ? 516L : 514L;
            } else if (m7799b == 2) {
                j9 = 16384;
            } else if (m7799b == 3) {
                j9 = 1;
            } else if (m7799b != 31) {
                switch (m7799b) {
                    case 5:
                        j9 = 256;
                        break;
                    case 6:
                    case 7:
                        j9 = 16;
                        break;
                    case 8:
                    case 9:
                        j9 = 32;
                        break;
                    case 10:
                        j9 = 4096;
                        break;
                    case 11:
                        j9 = 8;
                        break;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        j9 = 64;
                        break;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        j9 = 4194304;
                        break;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        j9 = 2621440;
                        break;
                    case AbstractC12295c.f51960e /* 15 */:
                        j9 = 262144;
                        break;
                    default:
                        j9 = 0;
                        break;
                }
            } else {
                j9 = 240640;
            }
            j10 |= j9;
        }
        boolean isEmpty = c11028l0.f46887v.isEmpty();
        Bundle bundle = c11028l0.f46885t;
        if (!isEmpty && !bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS")) {
            j10 &= -17;
        }
        if (!c11028l0.f46887v.isEmpty() && !bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            j10 &= -33;
        }
        if (!z8) {
            j10 &= -257;
        }
        long j11 = j10;
        int i13 = -1;
        if (c11100o1.mo5680Q0(17)) {
            int mo5699a0 = c11100o1.mo5699a0();
            AbstractC8323W abstractC8323W2 = AbstractC11107r.f47276a;
            j8 = mo5699a0 == -1 ? -1L : mo5699a0;
        } else {
            j8 = -1;
        }
        float f8 = c11100o1.mo5718k().f18258a;
        float f9 = (c11100o1.mo5673N() && z8) ? f8 : 0.0f;
        Bundle bundle2 = mo5724n != null ? new Bundle(mo5724n.f18254o) : new Bundle();
        bundle2.putAll(bundle);
        bundle2.putFloat("EXO_SPEED", f8);
        C4662M m18333b1 = c11100o1.m18333b1();
        if (m18333b1 != null) {
            String str2 = m18333b1.f18120a;
            if (!"".equals(str2)) {
                bundle2.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        long mo5670L0 = z8 ? c11100o1.mo5670L0() : -1L;
        long mo5651C = z8 ? c11100o1.mo5651C() : -1L;
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i14 = 0;
        while (i14 < c11028l0.f46886u.size()) {
            C11059b c11059b = (C11059b) c11028l0.f46886u.get(i14);
            C11112s1 c11112s1 = c11059b.f47021a;
            if (c11112s1 != null && c11059b.f47029i && c11112s1.f47302a == 0) {
                C11115t1 c11115t1 = c11028l0.f46888w;
                if (c11112s1 != null) {
                    c11115t1.getClass();
                }
                int i15 = c11059b.f47022b;
                if (i15 != i13) {
                }
            }
            i14++;
            c11028l0 = this;
            i13 = -1;
        }
        if (mo5724n != null) {
            AbstractC8323W abstractC8323W3 = AbstractC11107r.f47276a;
            int i16 = mo5724n.f18252m;
            if (i16 == -110) {
                i11 = 8;
            } else if (i16 == -109) {
                i11 = 11;
            } else if (i16 == -6) {
                i11 = 2;
            } else if (i16 == -2) {
                i11 = 1;
            } else if (i16 != 1) {
                switch (i16) {
                    case -107:
                        i11 = 9;
                        break;
                    case -106:
                        i11 = 7;
                        break;
                    case -105:
                        i11 = 6;
                        break;
                    case -104:
                        i11 = 5;
                        break;
                    case -103:
                        i11 = 4;
                        break;
                    case -102:
                        i11 = 3;
                        break;
                    default:
                        i11 = 0;
                        break;
                }
            } else {
                i11 = 10;
            }
            str = mo5724n.getMessage();
            i10 = i11;
        } else {
            str = null;
            i10 = 0;
        }
        return new C11281a0(i9, mo5670L0, mo5651C, f9, j11, i10, str, elapsedRealtime, arrayList, j8, bundle2);
    }

    /* renamed from: V */
    public final void m18023V(final int i8, final InterfaceC11026K0 interfaceC11026K0, final C11274U c11274u, final boolean z8) {
        C11008B0 c11008b0 = this.f46873h;
        if (c11008b0.m18003k()) {
            return;
        }
        if (c11274u != null) {
            AbstractC5617G.m9285b0(c11008b0.f46799l, new Runnable() { // from class: t3.C0
                @Override // java.lang.Runnable
                public final void run() {
                    C11028L0 c11028l0 = C11028L0.this;
                    C11008B0 c11008b02 = c11028l0.f46873h;
                    if (c11008b02.m18003k()) {
                        return;
                    }
                    boolean isActive = ((C11266L) c11028l0.f46877l.f47926n).f47904a.isActive();
                    int i9 = i8;
                    C11274U c11274u2 = c11274u;
                    if (!isActive) {
                        StringBuilder m16470x = AbstractC10303E.m16470x("Ignore incoming player command before initialization. command=", i9, ", pid=");
                        m16470x.append(c11274u2.f47931a.f47933b);
                        AbstractC5622e.m9364k("MediaSessionLegacyStub", m16470x.toString());
                        return;
                    }
                    C11114t0 m18027a0 = c11028l0.m18027a0(c11274u2);
                    if (!c11028l0.f46872g.m229y(m18027a0, i9)) {
                        if (i9 != 1 || c11008b02.f46807t.mo5653D()) {
                            return;
                        }
                        AbstractC5622e.m9364k("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    c11008b02.m18012u(m18027a0);
                    c11008b02.f46792e.getClass();
                    try {
                        interfaceC11026K0.mo88a(m18027a0);
                    } catch (RemoteException e3) {
                        AbstractC5622e.m9365l("MediaSessionLegacyStub", "Exception in " + m18027a0, e3);
                    }
                    if (z8) {
                        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                        sparseBooleanArray.append(i9, true);
                        c11008b02.m18009r(m18027a0, new C4676a0(new C4707q(sparseBooleanArray)));
                    }
                }
            });
            return;
        }
        AbstractC5622e.m9355b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i8);
    }

    /* renamed from: W */
    public final void m18024W(C11112s1 c11112s1, int i8, InterfaceC11026K0 interfaceC11026K0, C11274U c11274u) {
        if (c11274u != null) {
            AbstractC5617G.m9285b0(this.f46873h.f46799l, new RunnableC7427b0(this, c11112s1, i8, c11274u, interfaceC11026K0));
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = c11112s1;
        if (c11112s1 == null) {
            obj = Integer.valueOf(i8);
        }
        sb.append(obj);
        AbstractC5622e.m9355b("MediaSessionLegacyStub", sb.toString());
    }

    /* renamed from: Y */
    public final void m18025Y(C4662M c4662m, boolean z8) {
        m18023V(31, new C11033O(this, c4662m, z8), ((C11266L) this.f46877l.f47926n).mo18489c(), false);
    }

    /* renamed from: Z */
    public final void m18026Z(AbstractC8318Q abstractC8318Q) {
        this.f46887v = abstractC8318Q;
        Bundle bundle = this.f46885t;
        boolean z8 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z9 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        m18028b0();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z8 && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z9) {
            return;
        }
        ((C11266L) this.f46877l.f47926n).f47904a.setExtras(bundle);
    }

    /* renamed from: a0 */
    public final C11114t0 m18027a0(C11274U c11274u) {
        C11114t0 m219o = this.f46872g.m219o(c11274u);
        if (m219o == null) {
            C11114t0 c11114t0 = new C11114t0(c11274u, 0, 0, this.f46874i.m18524b(c11274u), new C11024J0(c11274u), Bundle.EMPTY);
            C11108r0 m18005n = this.f46873h.m18005n(c11114t0);
            this.f46872g.m205a(c11274u, c11114t0, m18005n.f47279a, m18005n.f47280b);
            C11008B0 c11008b0 = this.f46873h;
            if (!c11008b0.f46784A || !C11008B0.m17993l(c11114t0)) {
                c11008b0.f46792e.getClass();
            }
            m219o = c11114t0;
        }
        HandlerC6053q handlerC6053q = this.f46876k;
        long j8 = this.f46882q;
        handlerC6053q.removeMessages(1001, m219o);
        handlerC6053q.sendMessageDelayed(handlerC6053q.obtainMessage(1001, m219o), j8);
        return m219o;
    }

    /* renamed from: b0 */
    public final void m18028b0() {
        C8354n0 m18189e = C11059b.m18189e(C11059b.m18187c(this.f46887v, this.f46888w, this.f46889x), true, true);
        this.f46886u = m18189e;
        boolean z8 = !C11059b.m18186a(2, m18189e);
        Bundle bundle = this.f46885t;
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", z8);
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !C11059b.m18186a(3, this.f46886u));
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: c */
    public final void mo10042c(C11262H c11262h) {
        if (c11262h != null) {
            m18023V(20, new C7472y(this, c11262h, -1, 4), ((C11266L) this.f46877l.f47926n).mo18489c(), false);
        }
    }

    /* renamed from: c0 */
    public final void m18029c0(C11100o1 c11100o1) {
        AbstractC5617G.m9285b0(this.f46873h.f46799l, new RunnableC11016F0(this, c11100o1, 0));
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: d */
    public final void mo10043d(C11262H c11262h, int i8) {
        if (c11262h != null) {
            if (i8 == -1 || i8 >= 0) {
                m18023V(20, new C7472y(this, c11262h, i8, 4), ((C11266L) this.f46877l.f47926n).mo18489c(), false);
            }
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: e */
    public final void mo10044e(String str, Bundle bundle, ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            resultReceiver.send(0, this.f46873h.f46797j.m18395b());
        } else {
            C11112s1 c11112s1 = new C11112s1(str, Bundle.EMPTY);
            m18024W(c11112s1, 0, new C0565f(this, c11112s1, bundle, resultReceiver), ((C11266L) this.f46877l.f47926n).mo18489c());
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: g */
    public final void mo10045g(String str, Bundle bundle) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        C11112s1 c11112s1 = new C11112s1(str, Bundle.EMPTY);
        m18024W(c11112s1, 0, new C0044M(this, c11112s1, bundle, 5), ((C11266L) this.f46877l.f47926n).mo18489c());
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: h */
    public final void mo10046h() {
        m18023V(12, new C11012D0(this, 9), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: i */
    public final boolean mo3168i(Intent intent) {
        C11274U mo18489c = ((C11266L) this.f46877l.f47926n).mo18489c();
        mo18489c.getClass();
        return this.f46873h.m18007p(new C11114t0(mo18489c, 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: k */
    public final void mo3169k() {
        m18023V(1, new C11012D0(this, 0), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: n */
    public final void mo3170n() {
        m18023V(1, new C11012D0(this, 10), ((C11266L) this.f46877l.f47926n).mo18489c(), false);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: q */
    public final void mo10047q(String str, Bundle bundle) {
        m18025Y(m18020T(str, null, null, bundle), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: r */
    public final void mo10048r(String str, Bundle bundle) {
        m18025Y(m18020T(null, null, str, bundle), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: s */
    public final void mo10049s(Uri uri, Bundle bundle) {
        m18025Y(m18020T(null, uri, null, bundle), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: t */
    public final void mo10050t() {
        m18023V(2, new C11012D0(this, 5), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: u */
    public final void mo10051u(String str, Bundle bundle) {
        m18025Y(m18020T(str, null, null, bundle), false);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: v */
    public final void mo10052v(String str, Bundle bundle) {
        m18025Y(m18020T(null, null, str, bundle), false);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: w */
    public final void mo10053w(Uri uri, Bundle bundle) {
        m18025Y(m18020T(null, uri, null, bundle), false);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: x */
    public final void mo10054x(C11262H c11262h) {
        if (c11262h == null) {
            return;
        }
        m18023V(20, new C0087p(this, 23, c11262h), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: y */
    public final void mo10055y() {
        m18023V(11, new C11012D0(this, 4), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: z */
    public final void mo3171z(long j8) {
        m18023V(5, new C11014E0(this, j8, 1), ((C11266L) this.f46877l.f47926n).mo18489c(), true);
    }
}
