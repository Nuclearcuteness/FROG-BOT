package p246c3;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.graphics.drawable.IconCompat;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.C6642S1;
import com.google.android.gms.internal.cast.C6644T;
import com.google.android.gms.internal.cast.C6686d0;
import com.google.android.gms.internal.cast.C6694f0;
import com.google.android.gms.internal.cast.C6749t;
import com.google.android.gms.internal.cast.C6768x2;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import p007A7.C0178b;
import p049F5.C1100h;
import p112N.C3113J;
import p129P.AbstractC3489c;
import p134P5.AbstractC3556s;
import p172U1.C4670V;
import p188W.AbstractC5147m;
import p196W7.C5464C;
import p199X1.AbstractC5617G;
import p238b4.AbstractC6347b;
import p283g6.InterfaceC7515c;
import p307j1.AbstractC8894f;
import p307j1.AbstractC8900l;
import p307j1.AbstractC8901m;
import p307j1.AbstractC8902n;
import p307j1.AbstractC8903o;
import p307j1.AbstractC8910v;
import p307j1.C8897i;
import p307j1.C8899k;
import p384s.C10826f;
import p391s6.C10893d;
import p402u2.AbstractC11253y;
import p402u2.C11252x;

/* renamed from: c3.m */
/* loaded from: classes3.dex */
public final class C6483m implements InterfaceC7515c {

    /* renamed from: m */
    public final /* synthetic */ int f26158m;

    /* renamed from: n */
    public int f26159n;

    /* renamed from: o */
    public final Object f26160o;

    /* renamed from: p */
    public Object f26161p;

    /* renamed from: q */
    public Object f26162q;

    public /* synthetic */ C6483m(C6644T c6644t, String str, int i8, SharedPreferences sharedPreferences) {
        this.f26158m = 1;
        this.f26160o = c6644t;
        this.f26161p = str;
        this.f26159n = i8;
        this.f26162q = sharedPreferences;
    }

    /* renamed from: e */
    public static void m11237e(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    /* renamed from: a */
    public String m11238a(C5464C c5464c, Uri uri, int i8) {
        int i9 = this.f26159n;
        if (i9 == 1) {
            String encodeToString = Base64.encodeToString((c5464c.f22179b + ":" + c5464c.f22180c).getBytes(C11252x.f47858s), 0);
            String str = AbstractC5617G.f22445a;
            Locale locale = Locale.US;
            return AbstractC5147m.m8427F("Basic ", encodeToString);
        }
        if (i9 != 2) {
            throw new C4670V(null, new UnsupportedOperationException(), false, 4);
        }
        String str2 = (String) this.f26161p;
        String str3 = (String) this.f26160o;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String m18471g = AbstractC11253y.m18471g(i8);
            String str4 = c5464c.f22179b + ":" + str3 + ":" + c5464c.f22180c;
            Charset charset = C11252x.f47858s;
            String m9303k0 = AbstractC5617G.m9303k0(messageDigest.digest((AbstractC5617G.m9303k0(messageDigest.digest(str4.getBytes(charset))) + ":" + str2 + ":" + AbstractC5617G.m9303k0(messageDigest.digest((m18471g + ":" + uri).getBytes(charset)))).getBytes(charset)));
            String str5 = (String) this.f26162q;
            return str5.isEmpty() ? String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", c5464c.f22179b, str3, str2, uri, m9303k0) : String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", c5464c.f22179b, str3, str2, uri, m9303k0, str5);
        } catch (NoSuchAlgorithmException e3) {
            throw new C4670V(null, e3, false, 4);
        }
    }

    /* renamed from: b */
    public int m11239b() {
        int i8 = this.f26159n;
        if (i8 == 2) {
            return 2048;
        }
        if (i8 != 3) {
            return 0;
        }
        return Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
    }

    /* renamed from: c */
    public void m11240c() {
        HandlerThread handlerThread;
        synchronized (this.f26160o) {
            try {
                AbstractC3489c.m6426F(this.f26159n > 0);
                int i8 = this.f26159n - 1;
                this.f26159n = i8;
                if (i8 == 0 && (handlerThread = (HandlerThread) this.f26162q) != null) {
                    handlerThread.quit();
                    this.f26162q = null;
                    this.f26161p = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // p283g6.InterfaceC7515c
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo2178d(Object obj) {
        Bundle bundle = (Bundle) obj;
        C6644T c6644t = (C6644T) this.f26160o;
        C1100h c1100h = c6644t.f26885a;
        AbstractC3556s.m6544e(c1100h);
        String str = (String) this.f26161p;
        int i8 = this.f26159n;
        C6749t c6749t = c6644t.f26886b;
        if (i8 != 3) {
            if (i8 == 2) {
                i8 = 2;
            }
            if (i8 != 1 || i8 == 2) {
                C6694f0 c6694f0 = new C6694f0((SharedPreferences) this.f26162q, c6644t, c6644t.f26887c, bundle, str);
                c1100h.m2215a(new C6768x2(c6694f0));
                if (c6749t == null) {
                    C6686d0 c6686d0 = new C6686d0(0, c6694f0);
                    C6749t.f27167i.m3977b("register callback = %s", c6686d0);
                    AbstractC3556s.m6541b();
                    c6749t.f27169b.add(c6686d0);
                    return;
                }
                return;
            }
            return;
        }
        C0178b c0178b = new C0178b(c6644t, c6644t.f26887c, str);
        c1100h.m2215a(new C6642S1(c0178b));
        if (c6749t != null) {
            C6686d0 c6686d02 = new C6686d0(1, c0178b);
            C6749t.f27167i.m3977b("register callback = %s", c6686d02);
            AbstractC3556s.m6541b();
            c6749t.f27169b.add(c6686d02);
        }
        if (i8 != 1) {
        }
        C6694f0 c6694f02 = new C6694f0((SharedPreferences) this.f26162q, c6644t, c6644t.f26887c, bundle, str);
        c1100h.m2215a(new C6768x2(c6694f02));
        if (c6749t == null) {
        }
    }

    /* renamed from: f */
    public void m11241f() {
        this.f26159n = R.drawable.ic_notification;
    }

    public String toString() {
        switch (this.f26158m) {
            case 5:
                StringBuilder sb = new StringBuilder("{");
                for (int i8 = 0; i8 < this.f26159n; i8++) {
                    if (i8 != 0) {
                        sb.append(", ");
                    }
                    sb.append(((int[]) this.f26161p)[i8]);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C6483m(int i8) {
        this.f26158m = 5;
        this.f26162q = new int[i8];
        this.f26161p = new int[i8];
        this.f26160o = new C10893d[i8];
    }

    public C6483m() {
        this.f26158m = 2;
        this.f26160o = new Object();
        this.f26161p = null;
        this.f26162q = null;
        this.f26159n = 0;
    }

    public C6483m(C8899k c8899k) {
        ArrayList arrayList;
        int i8;
        ArrayList arrayList2;
        Bundle bundle;
        Bundle[] bundleArr;
        ArrayList arrayList3;
        int i9;
        ArrayList arrayList4;
        Notification.Action.Builder builder;
        Bundle bundle2;
        int i10;
        Bitmap m10288a;
        this.f26158m = 3;
        new ArrayList();
        this.f26162q = new Bundle();
        this.f26161p = c8899k;
        Context context = c8899k.f37210a;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            this.f26160o = AbstractC8901m.m14817a(context, c8899k.f37232w);
        } else {
            this.f26160o = new Notification.Builder(c8899k.f37210a);
        }
        Notification notification = c8899k.f37235z;
        ((Notification.Builder) this.f26160o).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c8899k.f37214e).setContentText(c8899k.f37215f).setContentInfo(null).setContentIntent(c8899k.f37216g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(c8899k.f37218i).setProgress(c8899k.f37223n, c8899k.f37224o, c8899k.f37225p);
        int i12 = 23;
        if (i11 < 23) {
            Notification.Builder builder2 = (Notification.Builder) this.f26160o;
            IconCompat iconCompat = c8899k.f37217h;
            if (iconCompat != null) {
                int i13 = iconCompat.f24573a;
                if (i13 == -1 && i11 >= 23) {
                    Object obj = iconCompat.f24574b;
                    if (obj instanceof Bitmap) {
                        m10288a = (Bitmap) obj;
                    }
                } else if (i13 == 1) {
                    m10288a = (Bitmap) iconCompat.f24574b;
                } else if (i13 == 5) {
                    m10288a = IconCompat.m10288a((Bitmap) iconCompat.f24574b, true);
                } else {
                    throw new IllegalStateException("called getBitmap() on " + iconCompat);
                }
                builder2.setLargeIcon(m10288a);
            }
            m10288a = null;
            builder2.setLargeIcon(m10288a);
        } else {
            Notification.Builder builder3 = (Notification.Builder) this.f26160o;
            IconCompat iconCompat2 = c8899k.f37217h;
            AbstractC8894f.m14779o(builder3, iconCompat2 == null ? null : iconCompat2.m10292e(context));
        }
        ((Notification.Builder) this.f26160o).setSubText(null).setUsesChronometer(c8899k.f37221l).setPriority(c8899k.f37219j);
        ArrayList arrayList5 = c8899k.f37211b;
        int size = arrayList5.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj2 = arrayList5.get(i14);
            i14++;
            C8897i c8897i = (C8897i) obj2;
            int i15 = Build.VERSION.SDK_INT;
            if (c8897i.f37199b == null && (i10 = c8897i.f37203f) != 0) {
                c8897i.f37199b = IconCompat.m10289b(null, "", i10);
            }
            IconCompat iconCompat3 = c8897i.f37199b;
            PendingIntent pendingIntent = c8897i.f37205h;
            CharSequence charSequence = c8897i.f37204g;
            if (i15 >= i12) {
                builder = AbstractC8894f.m14765a(iconCompat3 != null ? iconCompat3.m10292e(null) : null, charSequence, pendingIntent);
            } else {
                builder = new Notification.Action.Builder(iconCompat3 != null ? iconCompat3.m10290c() : 0, charSequence, pendingIntent);
            }
            AbstractC8910v[] abstractC8910vArr = c8897i.f37200c;
            if (abstractC8910vArr != null) {
                int length = abstractC8910vArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (abstractC8910vArr.length > 0) {
                    AbstractC8910v abstractC8910v = abstractC8910vArr[0];
                    throw null;
                }
                for (int i16 = 0; i16 < length; i16++) {
                    builder.addRemoteInput(remoteInputArr[i16]);
                }
            }
            Bundle bundle3 = c8897i.f37198a;
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            boolean z8 = c8897i.f37201d;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z8);
            int i17 = Build.VERSION.SDK_INT;
            if (i17 >= 24) {
                AbstractC8900l.m14814g(builder, z8);
            }
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i17 >= 28) {
                AbstractC8902n.m14847n(builder);
            }
            if (i17 >= 29) {
                AbstractC6347b.m10954f(builder);
            }
            if (i17 >= 31) {
                AbstractC8903o.m14849a(builder);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", c8897i.f37202e);
            builder.addExtras(bundle2);
            ((Notification.Builder) this.f26160o).addAction(builder.build());
            i12 = 23;
        }
        Bundle bundle4 = c8899k.f37230u;
        if (bundle4 != null) {
            ((Bundle) this.f26162q).putAll(bundle4);
        }
        int i18 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f26160o).setShowWhen(c8899k.f37220k);
        ((Notification.Builder) this.f26160o).setLocalOnly(c8899k.f37228s);
        ((Notification.Builder) this.f26160o).setGroup(c8899k.f37226q);
        ((Notification.Builder) this.f26160o).setSortKey(null);
        ((Notification.Builder) this.f26160o).setGroupSummary(c8899k.f37227r);
        this.f26159n = 0;
        ((Notification.Builder) this.f26160o).setCategory(c8899k.f37229t);
        ((Notification.Builder) this.f26160o).setColor(0);
        ((Notification.Builder) this.f26160o).setVisibility(c8899k.f37231v);
        ((Notification.Builder) this.f26160o).setPublicVersion(null);
        ((Notification.Builder) this.f26160o).setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList6 = c8899k.f37209B;
        ArrayList arrayList7 = c8899k.f37212c;
        if (i18 < 28) {
            if (arrayList7 == null) {
                arrayList4 = null;
            } else {
                arrayList4 = new ArrayList(arrayList7.size());
                Iterator it = arrayList7.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (arrayList4 != null) {
                if (arrayList6 == null) {
                    arrayList6 = arrayList4;
                } else {
                    C10826f c10826f = new C10826f(arrayList6.size() + arrayList4.size());
                    c10826f.addAll(arrayList4);
                    c10826f.addAll(arrayList6);
                    arrayList6 = new ArrayList(c10826f);
                }
            }
        }
        if (arrayList6 != null && !arrayList6.isEmpty()) {
            int size2 = arrayList6.size();
            int i19 = 0;
            while (i19 < size2) {
                Object obj3 = arrayList6.get(i19);
                i19++;
                ((Notification.Builder) this.f26160o).addPerson((String) obj3);
            }
        }
        ArrayList arrayList8 = c8899k.f37213d;
        if (arrayList8.size() > 0) {
            if (c8899k.f37230u == null) {
                c8899k.f37230u = new Bundle();
            }
            Bundle bundle5 = c8899k.f37230u.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i20 = 0;
            while (i20 < arrayList8.size()) {
                String num = Integer.toString(i20);
                C8897i c8897i2 = (C8897i) arrayList8.get(i20);
                Bundle bundle8 = new Bundle();
                if (c8897i2.f37199b != null || (i9 = c8897i2.f37203f) == 0) {
                    arrayList2 = arrayList8;
                } else {
                    arrayList2 = arrayList8;
                    c8897i2.f37199b = IconCompat.m10289b(null, "", i9);
                }
                IconCompat iconCompat4 = c8897i2.f37199b;
                bundle8.putInt("icon", iconCompat4 != null ? iconCompat4.m10290c() : 0);
                bundle8.putCharSequence("title", c8897i2.f37204g);
                bundle8.putParcelable("actionIntent", c8897i2.f37205h);
                Bundle bundle9 = c8897i2.f37198a;
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", c8897i2.f37201d);
                bundle8.putBundle("extras", bundle);
                AbstractC8910v[] abstractC8910vArr2 = c8897i2.f37200c;
                if (abstractC8910vArr2 == null) {
                    arrayList3 = arrayList7;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[abstractC8910vArr2.length];
                    arrayList3 = arrayList7;
                    if (abstractC8910vArr2.length > 0) {
                        AbstractC8910v abstractC8910v2 = abstractC8910vArr2[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", c8897i2.f37202e);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i20++;
                arrayList8 = arrayList2;
                arrayList7 = arrayList3;
            }
            arrayList = arrayList7;
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (c8899k.f37230u == null) {
                c8899k.f37230u = new Bundle();
            }
            c8899k.f37230u.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f26162q).putBundle("android.car.EXTENSIONS", bundle6);
        } else {
            arrayList = arrayList7;
        }
        int i21 = Build.VERSION.SDK_INT;
        if (i21 >= 24) {
            ((Notification.Builder) this.f26160o).setExtras(c8899k.f37230u);
            AbstractC8900l.m14815h((Notification.Builder) this.f26160o);
        }
        if (i21 >= 26) {
            AbstractC8901m.m14823g((Notification.Builder) this.f26160o);
            AbstractC8901m.m14829m((Notification.Builder) this.f26160o);
            AbstractC8901m.m14830n((Notification.Builder) this.f26160o);
            AbstractC8901m.m14831o((Notification.Builder) this.f26160o);
            AbstractC8901m.m14825i((Notification.Builder) this.f26160o, 0);
            if (!TextUtils.isEmpty(c8899k.f37232w)) {
                ((Notification.Builder) this.f26160o).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i21 >= 28) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
        if (i21 >= 29) {
            AbstractC6347b.m10952d((Notification.Builder) this.f26160o, c8899k.f37234y);
            AbstractC6347b.m10953e((Notification.Builder) this.f26160o);
        }
        if (i21 >= 31 && (i8 = c8899k.f37233x) != 0) {
            AbstractC8903o.m14850b((Notification.Builder) this.f26160o, i8);
        }
        if (c8899k.f37208A) {
            if (((C8899k) this.f26161p).f37227r) {
                this.f26159n = 2;
            } else {
                this.f26159n = 1;
            }
            ((Notification.Builder) this.f26160o).setVibrate(null);
            ((Notification.Builder) this.f26160o).setSound(null);
            int i22 = notification.defaults & (-4);
            notification.defaults = i22;
            ((Notification.Builder) this.f26160o).setDefaults(i22);
            if (i21 >= 26) {
                if (TextUtils.isEmpty(((C8899k) this.f26161p).f37226q)) {
                    ((Notification.Builder) this.f26160o).setGroup("silent");
                }
                AbstractC8901m.m14825i((Notification.Builder) this.f26160o, this.f26159n);
            }
        }
    }

    public C6483m(int i8, String str, String str2, String str3) {
        this.f26158m = 7;
        this.f26159n = i8;
        this.f26160o = str;
        this.f26161p = str2;
        this.f26162q = str3;
    }

    public C6483m(C3113J c3113j) {
        this.f26158m = 6;
        Context context = (Context) c3113j.f11145o;
        this.f26160o = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        AbstractC3489c.m6427G(notificationManager);
        this.f26161p = notificationManager;
        this.f26159n = R.drawable.media3_notification_small_icon;
    }

    public C6483m(int i8, String str, int i9, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.f26158m = 4;
        this.f26160o = str;
        this.f26159n = i9;
        if (arrayList == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f26162q = unmodifiableList;
        this.f26161p = bArr;
    }

    public C6483m(UUID uuid, int i8, byte[] bArr, UUID[] uuidArr) {
        this.f26158m = 0;
        this.f26160o = uuid;
        this.f26159n = i8;
        this.f26161p = bArr;
        this.f26162q = uuidArr;
    }
}
