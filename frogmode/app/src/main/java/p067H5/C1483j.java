package p067H5;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.C6030c;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.AbstractC6032A;
import android.support.v4.media.session.AbstractC6033B;
import android.support.v4.media.session.C6034C;
import android.support.v4.media.session.C6044h;
import android.support.v4.media.session.C6057u;
import android.support.v4.media.session.C6062z;
import android.support.v4.media.session.InterfaceC6038b;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.frogmode.skeleton.R;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.internal.cast.AbstractC6769y;
import com.google.android.gms.internal.cast.BinderC6737q;
import java.util.ArrayList;
import p007A7.C0178b;
import p037E2.RunnableC0732n;
import p040E5.C0884l;
import p040E5.C0888p;
import p040E5.C0890r;
import p049F5.C1090F;
import p049F5.C1094b;
import p049F5.C1095c;
import p049F5.C1100h;
import p058G5.AbstractC1302e;
import p058G5.C1298a;
import p058G5.C1301d;
import p058G5.C1303f;
import p058G5.C1305h;
import p058G5.C1320w;
import p083J5.AbstractC1929a;
import p083J5.C1930b;
import p095L.C2770w;
import p126O5.C3474a;
import p134P5.AbstractC3556s;
import p188W.AbstractC5147m;
import p220Z5.HandlerC5847e;
import p384s.C10825e;
import p403u3.C11272S;

/* renamed from: H5.j */
/* loaded from: classes3.dex */
public final class C1483j {

    /* renamed from: v */
    public static final C1930b f5183v = new C1930b("MediaSessionManager", null);

    /* renamed from: a */
    public final Context f5184a;

    /* renamed from: b */
    public final C1095c f5185b;

    /* renamed from: c */
    public final BinderC6737q f5186c;

    /* renamed from: d */
    public final C1100h f5187d;

    /* renamed from: e */
    public final C1303f f5188e;

    /* renamed from: f */
    public final ComponentName f5189f;

    /* renamed from: g */
    public final ComponentName f5190g;

    /* renamed from: h */
    public final C0178b f5191h;

    /* renamed from: i */
    public final C0178b f5192i;

    /* renamed from: j */
    public final C1480g f5193j;

    /* renamed from: k */
    public final HandlerC5847e f5194k;

    /* renamed from: l */
    public final RunnableC0732n f5195l;

    /* renamed from: m */
    public final C1090F f5196m;

    /* renamed from: n */
    public C1305h f5197n;

    /* renamed from: o */
    public CastDevice f5198o;

    /* renamed from: p */
    public C6062z f5199p;

    /* renamed from: q */
    public boolean f5200q;

    /* renamed from: r */
    public PlaybackStateCompat.CustomAction f5201r;

    /* renamed from: s */
    public PlaybackStateCompat.CustomAction f5202s;

    /* renamed from: t */
    public PlaybackStateCompat.CustomAction f5203t;

    /* renamed from: u */
    public PlaybackStateCompat.CustomAction f5204u;

    public C1483j(Context context, C1095c c1095c, BinderC6737q binderC6737q) {
        C1100h c1100h;
        C1303f c1303f;
        this.f5184a = context;
        this.f5185b = c1095c;
        this.f5186c = binderC6737q;
        C1930b c1930b = C1094b.f3856k;
        AbstractC3556s.m6541b();
        C1094b c1094b = C1094b.f3858m;
        C1480g c1480g = null;
        if (c1094b != null) {
            AbstractC3556s.m6541b();
            c1100h = c1094b.f3861c;
        } else {
            c1100h = null;
        }
        this.f5187d = c1100h;
        C1298a c1298a = c1095c.f3879r;
        this.f5188e = c1298a == null ? null : c1298a.f4438p;
        this.f5196m = new C1090F(2, this);
        String str = c1298a == null ? null : c1298a.f4436n;
        this.f5189f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = c1298a == null ? null : c1298a.f4435m;
        this.f5190g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        C0178b c0178b = new C0178b(context);
        this.f5191h = c0178b;
        c0178b.f636q = new C1481h(this, 0);
        C0178b c0178b2 = new C0178b(context);
        this.f5192i = c0178b2;
        c0178b2.f636q = new C1481h(this, 1);
        this.f5194k = new HandlerC5847e(Looper.getMainLooper(), 3);
        C1930b c1930b2 = C1480g.f5159u;
        C1298a c1298a2 = c1095c.f3879r;
        if (c1298a2 != null && (c1303f = c1298a2.f4438p) != null) {
            C1320w c1320w = c1303f.f4489R;
            if (c1320w != null) {
                ArrayList m3182a = AbstractC1484k.m3182a(c1320w);
                int[] m3183b = AbstractC1484k.m3183b(c1320w);
                int size = m3182a == null ? 0 : m3182a.size();
                C1930b c1930b3 = C1480g.f5159u;
                if (m3182a == null || m3182a.isEmpty()) {
                    Log.e(c1930b3.f6967a, c1930b3.m3979d(AbstractC1302e.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (m3182a.size() > 5) {
                    Log.e(c1930b3.f6967a, c1930b3.m3979d(AbstractC1302e.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (m3183b == null || (m3183b.length) == 0) {
                    Log.e(c1930b3.f6967a, c1930b3.m3979d(AbstractC1302e.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i8 : m3183b) {
                        if (i8 < 0 || i8 >= size) {
                            Log.e(c1930b3.f6967a, c1930b3.m3979d(AbstractC1302e.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            c1480g = new C1480g(context);
        }
        this.f5193j = c1480g;
        this.f5195l = new RunnableC0732n(4, this);
    }

    /* renamed from: a */
    public final void m3172a(C1305h c1305h, CastDevice castDevice) {
        ComponentName componentName;
        C1095c c1095c = this.f5185b;
        C1298a c1298a = c1095c == null ? null : c1095c.f3879r;
        if (this.f5200q || c1095c == null || c1298a == null || this.f5188e == null || c1305h == null || castDevice == null || (componentName = this.f5190g) == null) {
            f5183v.m3977b("skip attaching media session", new Object[0]);
            return;
        }
        this.f5197n = c1305h;
        c1305h.m2768o(this.f5196m);
        this.f5198o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        int i8 = AbstractC6769y.f27197a;
        Context context = this.f5184a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, i8);
        if (c1298a.f4440r) {
            C6062z c6062z = new C6062z(context, componentName, broadcast);
            this.f5199p = c6062z;
            m3181j(0, null);
            CastDevice castDevice2 = this.f5198o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.f26627p)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.f5198o.f26627p);
                C10825e c10825e = MediaMetadataCompat.f24034p;
                if (c10825e.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) c10825e.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    throw new IllegalArgumentException("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                }
                bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                c6062z.m10089Z(new MediaMetadataCompat(bundle));
            }
            c6062z.m10088X(new C1482i(this), null);
            c6062z.m10087W(true);
            this.f5186c.m12022Q1(c6062z);
        }
        this.f5200q = true;
        m3173b();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3173b() {
        MediaInfo m2756c;
        C0884l c0884l;
        boolean z8;
        boolean z9;
        C1479f c1479f;
        C2770w c2770w;
        Uri uri;
        C0888p m2755b;
        MediaInfo mediaInfo;
        C1305h c1305h = this.f5197n;
        if (c1305h == null) {
            return;
        }
        int m2771r = c1305h.m2771r();
        MediaInfo m2756c2 = c1305h.m2756c();
        if (c1305h.m2763j() && (m2755b = c1305h.m2755b()) != null && (mediaInfo = m2755b.f3187m) != null) {
            m2756c2 = mediaInfo;
        }
        m3181j(m2771r, m2756c2);
        if (!c1305h.m2760g()) {
            m3179h();
            m3180i();
            return;
        }
        if (m2771r != 0) {
            C1480g c1480g = this.f5193j;
            if (c1480g != null) {
                f5183v.m3977b("Update media notification.", new Object[0]);
                CastDevice castDevice = this.f5198o;
                C1305h c1305h2 = this.f5197n;
                C6062z c6062z = this.f5199p;
                if (castDevice != null && c1305h2 != null && c6062z != null && (m2756c = c1305h2.m2756c()) != null && (c0884l = m2756c.f26651p) != null) {
                    C0890r m2757d = c1305h2.m2757d();
                    if (m2757d != null) {
                        int i8 = m2757d.f3199B;
                        if (i8 == 1 || i8 == 2 || i8 == 3) {
                            z8 = true;
                            z9 = true;
                        } else {
                            Integer num = (Integer) m2757d.f3207J.get(m2757d.f3210o);
                            if (num != null) {
                                boolean z10 = num.intValue() > 0;
                                if (num.intValue() < m2757d.f3200C.size() - 1) {
                                    z9 = z10;
                                    z8 = true;
                                } else {
                                    z9 = z10;
                                    z8 = false;
                                }
                            }
                        }
                        boolean z11 = c1305h2.m2758e() != 2;
                        String m1966b = c0884l.m1966b("com.google.android.gms.cast.metadata.TITLE");
                        MediaSessionCompat$Token mediaSessionCompat$Token = ((C6057u) c6062z.f24121n).f24110c;
                        int i9 = m2756c.f26649n;
                        String str = castDevice.f26627p;
                        C1479f c1479f2 = new C1479f(z11, i9, m1966b, str, mediaSessionCompat$Token, z8, z9);
                        boolean z12 = z8;
                        boolean z13 = z9;
                        c1479f = c1480g.f5170k;
                        if (c1479f != null || z11 != c1479f.f5153b || i9 != c1479f.f5154c || !AbstractC1929a.m3974e(m1966b, c1479f.f5155d) || !AbstractC1929a.m3974e(str, c1479f.f5156e) || z12 != c1479f.f5157f || z13 != c1479f.f5158g) {
                            c1480g.f5170k = c1479f2;
                            c1480g.m3164b();
                        }
                        ArrayList arrayList = c0884l.f3168m;
                        C2770w c2770w2 = new C2770w((arrayList != null || arrayList.isEmpty()) ? null : (C3474a) arrayList.get(0));
                        c2770w = c1480g.f5171l;
                        uri = (Uri) c2770w2.f9798n;
                        if (c2770w != null || !AbstractC1929a.m3974e(uri, (Uri) c2770w.f9798n)) {
                            C11272S c11272s = new C11272S(c1480g, false, c2770w2, 7);
                            C0178b c0178b = c1480g.f5168i;
                            c0178b.f636q = c11272s;
                            c0178b.m454y(uri);
                        }
                    }
                    z8 = false;
                    z9 = false;
                    if (c1305h2.m2758e() != 2) {
                    }
                    String m1966b2 = c0884l.m1966b("com.google.android.gms.cast.metadata.TITLE");
                    MediaSessionCompat$Token mediaSessionCompat$Token2 = ((C6057u) c6062z.f24121n).f24110c;
                    int i92 = m2756c.f26649n;
                    String str2 = castDevice.f26627p;
                    C1479f c1479f22 = new C1479f(z11, i92, m1966b2, str2, mediaSessionCompat$Token2, z8, z9);
                    boolean z122 = z8;
                    boolean z132 = z9;
                    c1479f = c1480g.f5170k;
                    if (c1479f != null) {
                    }
                    c1480g.f5170k = c1479f22;
                    c1480g.m3164b();
                    ArrayList arrayList2 = c0884l.f3168m;
                    C2770w c2770w22 = new C2770w((arrayList2 != null || arrayList2.isEmpty()) ? null : (C3474a) arrayList2.get(0));
                    c2770w = c1480g.f5171l;
                    uri = (Uri) c2770w22.f9798n;
                    if (c2770w != null) {
                    }
                    C11272S c11272s2 = new C11272S(c1480g, false, c2770w22, 7);
                    C0178b c0178b2 = c1480g.f5168i;
                    c0178b2.f636q = c11272s2;
                    c0178b2.m454y(uri);
                }
            }
            if (c1305h.m2763j()) {
                return;
            }
            m3178g(true);
        }
    }

    /* renamed from: c */
    public final long m3174c(String str, int i8, Bundle bundle) {
        char c6;
        long j8;
        int hashCode = str.hashCode();
        if (hashCode == -945151566) {
            if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                c6 = 2;
            }
            c6 = 65535;
        } else if (hashCode != -945080078) {
            if (hashCode == 235550565 && str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                c6 = 0;
            }
            c6 = 65535;
        } else {
            if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                c6 = 1;
            }
            c6 = 65535;
        }
        if (c6 == 0) {
            if (i8 == 3) {
                j8 = 514;
                i8 = 3;
            } else {
                j8 = 512;
            }
            if (i8 != 2) {
                return j8;
            }
            return 516L;
        }
        if (c6 == 1) {
            C1305h c1305h = this.f5197n;
            if (c1305h != null && c1305h.m2760g()) {
                C0890r m2757d = c1305h.m2757d();
                AbstractC3556s.m6544e(m2757d);
                if ((m2757d.f3215t & 128) != 0 || m2757d.f3199B != 0) {
                    return 16L;
                }
                Integer num = (Integer) m2757d.f3207J.get(m2757d.f3210o);
                if (num != null && num.intValue() > 0) {
                    return 16L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            return 0L;
        }
        if (c6 != 2) {
            return 0L;
        }
        C1305h c1305h2 = this.f5197n;
        if (c1305h2 != null && c1305h2.m2760g()) {
            C0890r m2757d2 = c1305h2.m2757d();
            AbstractC3556s.m6544e(m2757d2);
            if ((m2757d2.f3215t & 64) != 0 || m2757d2.f3199B != 0) {
                return 32L;
            }
            Integer num2 = (Integer) m2757d2.f3207J.get(m2757d2.f3210o);
            if (num2 != null && num2.intValue() < m2757d2.f3200C.size() - 1) {
                return 32L;
            }
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        return 0L;
    }

    /* renamed from: d */
    public final Uri m3175d(C0884l c0884l) {
        C1298a c1298a = this.f5185b.f3879r;
        if (c1298a != null) {
            c1298a.m2677b();
        }
        ArrayList arrayList = c0884l.f3168m;
        C3474a c3474a = arrayList != null && !arrayList.isEmpty() ? (C3474a) c0884l.f3168m.get(0) : null;
        if (c3474a == null) {
            return null;
        }
        return c3474a.f12586n;
    }

    /* renamed from: e */
    public final void m3176e(Bitmap bitmap, int i8) {
        MediaMetadata metadata;
        C6062z c6062z = this.f5199p;
        if (c6062z == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        C6062z c6062z2 = this.f5199p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (c6062z2 != null && (metadata = ((C6044h) ((C2770w) c6062z2.f24122o).f9798n).f24090a.getMetadata()) != null) {
            C10825e c10825e = MediaMetadataCompat.f24034p;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.f24039n = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        C6030c c6030c = mediaMetadataCompat == null ? new C6030c(0) : new C6030c(mediaMetadataCompat);
        String str = i8 == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART";
        C10825e c10825e2 = MediaMetadataCompat.f24034p;
        if (c10825e2.containsKey(str) && ((Integer) c10825e2.get(str)).intValue() != 2) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("The ", str, " key cannot be used to put a Bitmap"));
        }
        Bundle bundle = c6030c.f24044b;
        bundle.putParcelable(str, bitmap);
        c6062z.m10089Z(new MediaMetadataCompat(bundle));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: f */
    public final void m3177f(C6034C c6034c, String str, C1301d c1301d) {
        char c6;
        PlaybackStateCompat.CustomAction customAction;
        switch (str.hashCode()) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        Context context = this.f5184a;
        C1303f c1303f = this.f5188e;
        if (c6 == 0) {
            if (this.f5201r == null && c1303f != null) {
                C1930b c1930b = AbstractC1484k.f5205a;
                long j8 = c1303f.f4494o;
                int i8 = j8 == 10000 ? c1303f.f4483L : j8 != 30000 ? c1303f.f4482K : c1303f.f4484M;
                int i9 = j8 == 10000 ? c1303f.f4503x : j8 != 30000 ? c1303f.f4502w : c1303f.f4504y;
                String string = context.getResources().getString(i8);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_FORWARD)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i9 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f5201r = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string, i9, null);
            }
            customAction = this.f5201r;
        } else if (c6 == 1) {
            if (this.f5202s == null && c1303f != null) {
                C1930b c1930b2 = AbstractC1484k.f5205a;
                long j9 = c1303f.f4494o;
                int i10 = j9 == 10000 ? c1303f.f4486O : j9 != 30000 ? c1303f.f4485N : c1303f.f4487P;
                int i11 = j9 == 10000 ? c1303f.f4472A : j9 != 30000 ? c1303f.f4505z : c1303f.f4473B;
                String string2 = context.getResources().getString(i10);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_REWIND)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string2)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i11 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f5202s = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string2, i11, null);
            }
            customAction = this.f5202s;
        } else if (c6 == 2) {
            if (this.f5203t == null && c1303f != null) {
                String string3 = context.getResources().getString(c1303f.f4488Q);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string3)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                int i12 = c1303f.f4474C;
                if (i12 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f5203t = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string3, i12, null);
            }
            customAction = this.f5203t;
        } else if (c6 == 3) {
            if (this.f5204u == null && c1303f != null) {
                String string4 = context.getResources().getString(c1303f.f4488Q);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string4)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                int i13 = c1303f.f4474C;
                if (i13 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f5204u = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string4, i13, null);
            }
            customAction = this.f5204u;
        } else if (c1301d == null) {
            customAction = null;
        } else {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("You must specify an action to build a CustomAction");
            }
            String str2 = c1301d.f4459o;
            if (TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("You must specify a name to build a CustomAction");
            }
            int i14 = c1301d.f4458n;
            if (i14 == 0) {
                throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
            }
            customAction = new PlaybackStateCompat.CustomAction(str, str2, i14, null);
        }
        if (customAction != null) {
            c6034c.f24045a.add(customAction);
        }
    }

    /* renamed from: g */
    public final void m3178g(boolean z8) {
        if (this.f5185b.f3880s) {
            RunnableC0732n runnableC0732n = this.f5195l;
            HandlerC5847e handlerC5847e = this.f5194k;
            if (runnableC0732n != null) {
                handlerC5847e.removeCallbacks(runnableC0732n);
            }
            Context context = this.f5184a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z8) {
                    handlerC5847e.postDelayed(runnableC0732n, 1000L);
                }
            }
        }
    }

    /* renamed from: h */
    public final void m3179h() {
        C1480g c1480g = this.f5193j;
        if (c1480g != null) {
            f5183v.m3977b("Stopping media notification.", new Object[0]);
            C0178b c0178b = c1480g.f5168i;
            c0178b.m455z();
            c0178b.f636q = null;
            NotificationManager notificationManager = c1480g.f5161b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    /* renamed from: i */
    public final void m3180i() {
        if (this.f5185b.f3880s) {
            this.f5194k.removeCallbacks(this.f5195l);
            Context context = this.f5184a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }

    /* renamed from: j */
    public final void m3181j(int i8, MediaInfo mediaInfo) {
        PlaybackStateCompat m9951a;
        C6062z c6062z;
        C0884l c0884l;
        MediaMetadata metadata;
        int i9;
        MediaMetadataCompat createFromParcel;
        Bitmap bitmap;
        PendingIntent activity;
        C6062z c6062z2 = this.f5199p;
        if (c6062z2 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        C6034C c6034c = new C6034C();
        C1305h c1305h = this.f5197n;
        if (c1305h == null || this.f5193j == null) {
            m9951a = c6034c.m9951a();
        } else {
            long m2754a = (c1305h.m2771r() == 0 || c1305h.m2762i()) ? 0L : c1305h.m2754a();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c6034c.f24046b = i8;
            c6034c.f24047c = m2754a;
            c6034c.f24050f = elapsedRealtime;
            c6034c.f24048d = 1.0f;
            if (i8 == 0) {
                m9951a = c6034c.m9951a();
            } else {
                C1303f c1303f = this.f5188e;
                C1320w c1320w = c1303f != null ? c1303f.f4489R : null;
                C1305h c1305h2 = this.f5197n;
                long j8 = (c1305h2 == null || c1305h2.m2762i() || this.f5197n.m2766m()) ? 0L : 256L;
                if (c1320w != null) {
                    ArrayList m3182a = AbstractC1484k.m3182a(c1320w);
                    if (m3182a != null) {
                        int size = m3182a.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = m3182a.get(i10);
                            i10++;
                            C1301d c1301d = (C1301d) obj;
                            String str = c1301d.f4457m;
                            if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                j8 = m3174c(str, i8, bundle) | j8;
                            } else {
                                m3177f(c6034c, str, c1301d);
                            }
                        }
                    }
                } else {
                    C1303f c1303f2 = this.f5188e;
                    if (c1303f2 != null) {
                        ArrayList arrayList = c1303f2.f4492m;
                        int size2 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayList.get(i11);
                            i11++;
                            String str2 = (String) obj2;
                            if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                j8 |= m3174c(str2, i8, bundle);
                            } else {
                                m3177f(c6034c, str2, null);
                            }
                        }
                    }
                }
                c6034c.f24049e = j8;
                m9951a = c6034c.m9951a();
            }
        }
        C6057u c6057u = (C6057u) c6062z2.f24121n;
        c6057u.f24113f = m9951a;
        synchronized (c6057u.f24111d) {
            for (int beginBroadcast = c6057u.f24112e.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                try {
                    ((InterfaceC6038b) c6057u.f24112e.getBroadcastItem(beginBroadcast)).mo9957H1(m9951a);
                } catch (RemoteException unused) {
                }
            }
            c6057u.f24112e.finishBroadcast();
        }
        MediaSession mediaSession = c6057u.f24108a;
        if (m9951a.f24076x == null) {
            PlaybackState.Builder m9928d = AbstractC6032A.m9928d();
            AbstractC6032A.m9948x(m9928d, m9951a.f24065m, m9951a.f24066n, m9951a.f24068p, m9951a.f24072t);
            AbstractC6032A.m9945u(m9928d, m9951a.f24067o);
            AbstractC6032A.m9943s(m9928d, m9951a.f24069q);
            AbstractC6032A.m9946v(m9928d, m9951a.f24071s);
            ArrayList arrayList2 = m9951a.f24073u;
            int size3 = arrayList2.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj3 = arrayList2.get(i12);
                i12++;
                PlaybackStateCompat.CustomAction customAction = (PlaybackStateCompat.CustomAction) obj3;
                PlaybackState.CustomAction customAction2 = customAction.f24081q;
                if (customAction2 == null) {
                    PlaybackState.CustomAction.Builder m9929e = AbstractC6032A.m9929e(customAction.f24077m, customAction.f24078n, customAction.f24079o);
                    AbstractC6032A.m9947w(m9929e, customAction.f24080p);
                    customAction2 = AbstractC6032A.m9926b(m9929e);
                }
                AbstractC6032A.m9925a(m9928d, customAction2);
            }
            AbstractC6032A.m9944t(m9928d, m9951a.f24074v);
            AbstractC6033B.m9950b(m9928d, m9951a.f24075w);
            m9951a.f24076x = AbstractC6032A.m9927c(m9928d);
        }
        mediaSession.setPlaybackState(m9951a.f24076x);
        C1303f c1303f3 = this.f5188e;
        if (c1303f3 != null && c1303f3.f4490S) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        }
        C1303f c1303f4 = this.f5188e;
        if (c1303f4 != null && c1303f4.f4491T) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            ((C6057u) c6062z2.f24121n).f24108a.setExtras(bundle);
        }
        if (i8 == 0) {
            c6062z2.m10089Z(new MediaMetadataCompat(new Bundle()));
            return;
        }
        if (this.f5197n != null) {
            if (this.f5189f == null) {
                activity = null;
            } else {
                Intent intent = new Intent();
                intent.setComponent(this.f5189f);
                activity = PendingIntent.getActivity(this.f5184a, 0, intent, AbstractC6769y.f27197a | 134217728);
            }
            if (activity != null) {
                ((C6057u) c6062z2.f24121n).f24108a.setSessionActivity(activity);
            }
        }
        C1305h c1305h3 = this.f5197n;
        if (c1305h3 == null || (c6062z = this.f5199p) == null || mediaInfo == null || (c0884l = mediaInfo.f26651p) == null) {
            return;
        }
        long j9 = c1305h3.m2762i() ? 0L : mediaInfo.f26652q;
        String m1966b = c0884l.m1966b("com.google.android.gms.cast.metadata.TITLE");
        String m1966b2 = c0884l.m1966b("com.google.android.gms.cast.metadata.SUBTITLE");
        C6062z c6062z3 = this.f5199p;
        if (c6062z3 == null || (metadata = ((C6044h) ((C2770w) c6062z3.f24122o).f9798n).f24090a.getMetadata()) == null) {
            i9 = 0;
            createFromParcel = null;
        } else {
            C10825e c10825e = MediaMetadataCompat.f24034p;
            Parcel obtain = Parcel.obtain();
            i9 = 0;
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.f24039n = metadata;
        }
        C6030c c6030c = createFromParcel == null ? new C6030c(i9) : new C6030c(createFromParcel);
        C10825e c10825e2 = MediaMetadataCompat.f24034p;
        if (c10825e2.containsKey("android.media.metadata.DURATION") && ((Integer) c10825e2.get("android.media.metadata.DURATION")).intValue() != 0) {
            throw new IllegalArgumentException("The android.media.metadata.DURATION key cannot be used to put a long");
        }
        c6030c.f24044b.putLong("android.media.metadata.DURATION", j9);
        if (m1966b != null) {
            c6030c.m9912d("android.media.metadata.TITLE", m1966b);
            c6030c.m9912d("android.media.metadata.DISPLAY_TITLE", m1966b);
        }
        if (m1966b2 != null) {
            c6030c.m9912d("android.media.metadata.DISPLAY_SUBTITLE", m1966b2);
        }
        c6062z.m10089Z(new MediaMetadataCompat(c6030c.f24044b));
        Uri m3175d = m3175d(c0884l);
        if (m3175d != null) {
            this.f5191h.m454y(m3175d);
            bitmap = null;
        } else {
            bitmap = null;
            m3176e(null, 0);
        }
        Uri m3175d2 = m3175d(c0884l);
        if (m3175d2 != null) {
            this.f5192i.m454y(m3175d2);
        } else {
            m3176e(bitmap, 3);
        }
    }
}
