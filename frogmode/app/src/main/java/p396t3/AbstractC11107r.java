package p396t3;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.C6030c;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.Log;
import com.frogmode.skeleton.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import p172U1.AbstractC4686f0;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4664O;
import p172U1.C4665P;
import p172U1.C4671W;
import p172U1.C4672X;
import p172U1.C4681d;
import p172U1.C4690h0;
import p172U1.C4696k0;
import p172U1.C4721x;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8323W;
import p301i6.C8316O;
import p301i6.C8354n0;
import p339m6.InterfaceFutureC10167G;
import p349o.AbstractC10303E;
import p403u3.C11262H;
import p403u3.C11263I;
import p403u3.C11280a;
import p403u3.C11281a0;
import p403u3.C11282b;
import p403u3.C11283b0;

/* renamed from: t3.r */
/* loaded from: classes3.dex */
public abstract class AbstractC11107r {

    /* renamed from: a */
    public static final AbstractC8323W f47276a;

    static {
        int i8 = AbstractC8323W.f35912o;
        Object[] objArr = new Object[32];
        objArr[0] = "android.media.metadata.TITLE";
        objArr[1] = "android.media.metadata.ARTIST";
        objArr[2] = "android.media.metadata.DURATION";
        objArr[3] = "android.media.metadata.ALBUM";
        objArr[4] = "android.media.metadata.AUTHOR";
        objArr[5] = "android.media.metadata.WRITER";
        System.arraycopy(new String[]{"android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"}, 0, objArr, 6, 26);
        f47276a = AbstractC8323W.m13941o(32, objArr);
    }

    /* renamed from: a */
    public static long m18341a(C11281a0 c11281a0, C11263I c11263i, long j8) {
        long j9 = c11281a0 == null ? 0L : c11281a0.f47953o;
        long m18343c = m18343c(c11281a0, c11263i, j8);
        long m18344d = m18344d(c11263i);
        return m18344d == -9223372036854775807L ? Math.max(m18343c, j9) : AbstractC5617G.m9300j(j9, m18343c, m18344d);
    }

    /* renamed from: b */
    public static byte[] m18342b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static long m18343c(C11281a0 c11281a0, C11263I c11263i, long j8) {
        if (c11281a0 == null) {
            return 0L;
        }
        long j9 = c11281a0.f47952n;
        if (c11281a0.f47951m == 3) {
            j9 = Math.max(0L, j9 + ((long) (c11281a0.f47954p * ((j8 == -9223372036854775807L ? null : Long.valueOf(j8)) != null ? r2.longValue() : SystemClock.elapsedRealtime() - c11281a0.f47958t))));
        }
        long j10 = j9;
        long m18344d = m18344d(c11263i);
        return m18344d == -9223372036854775807L ? Math.max(0L, j10) : AbstractC5617G.m9300j(j10, 0L, m18344d);
    }

    /* renamed from: d */
    public static long m18344d(C11263I c11263i) {
        if (c11263i == null || !c11263i.f47900m.containsKey("android.media.metadata.DURATION")) {
            return -9223372036854775807L;
        }
        long m18480a = c11263i.m18480a("android.media.metadata.DURATION");
        if (m18480a <= 0) {
            return -9223372036854775807L;
        }
        return m18480a;
    }

    /* renamed from: e */
    public static long m18345e(int i8) {
        switch (i8) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unrecognized FolderType: "));
        }
    }

    /* renamed from: f */
    public static int m18346f(long j8) {
        if (j8 == 0) {
            return 0;
        }
        if (j8 == 1) {
            return 1;
        }
        if (j8 == 2) {
            return 2;
        }
        if (j8 == 3) {
            return 3;
        }
        if (j8 == 4) {
            return 4;
        }
        if (j8 == 5) {
            return 5;
        }
        return j8 == 6 ? 6 : 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: g */
    public static C11262H m18347g(C4662M c4662m, Bitmap bitmap) {
        CharSequence charSequence;
        CharSequence charSequence2;
        char c6;
        CharSequence charSequence3;
        String str = c4662m.f18120a.equals("") ? null : c4662m.f18120a;
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        C4665P c4665p = c4662m.f18123d;
        Bundle bundle = c4665p.f18207I;
        if (bundle != null) {
            bundle = new Bundle(bundle);
        }
        Integer num = c4665p.f18224p;
        boolean z8 = (num == null || num.intValue() == -1) ? false : true;
        Integer num2 = c4665p.f18206H;
        boolean z9 = num2 != null;
        if (z8 || z9) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (z8) {
                num.getClass();
                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", m18345e(num.intValue()));
            }
            if (z9) {
                num2.getClass();
                bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num2.intValue());
            }
        }
        AbstractC8318Q abstractC8318Q = c4665p.f18208J;
        if (!abstractC8318Q.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(abstractC8318Q));
        }
        CharSequence charSequence4 = c4665p.f18209a;
        CharSequence charSequence5 = c4665p.f18214f;
        CharSequence charSequence6 = c4665p.f18213e;
        if (charSequence6 != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence4);
            charSequence = charSequence6;
            charSequence2 = c4665p.f18215g;
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 3; i8 < i10; i10 = 3) {
                String[] strArr = C11263I.f47899p;
                if (i9 < strArr.length) {
                    int i11 = i9 + 1;
                    String str2 = strArr[i9];
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1853648227:
                            if (str2.equals("android.media.metadata.ARTIST")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1224124471:
                            if (str2.equals("android.media.metadata.WRITER")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 194702059:
                            if (str2.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1684534006:
                            if (str2.equals("android.media.metadata.COMPOSER")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1879671865:
                            if (str2.equals("android.media.metadata.ALBUM")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1897146402:
                            if (str2.equals("android.media.metadata.TITLE")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1965214221:
                            if (str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            charSequence3 = c4665p.f18210b;
                            break;
                        case 1:
                            charSequence3 = c4665p.f18234z;
                            break;
                        case 2:
                            charSequence3 = charSequence5;
                            break;
                        case 3:
                            charSequence3 = c4665p.f18199A;
                            break;
                        case 4:
                            charSequence3 = c4665p.f18211c;
                            break;
                        case 5:
                            charSequence3 = charSequence4;
                            break;
                        case 6:
                            charSequence3 = c4665p.f18212d;
                            break;
                        default:
                            charSequence3 = null;
                            break;
                    }
                    if (!TextUtils.isEmpty(charSequence3)) {
                        charSequenceArr[i8] = charSequence3;
                        i8++;
                    }
                    i9 = i11;
                } else {
                    CharSequence charSequence7 = charSequenceArr[0];
                    charSequence5 = charSequenceArr[1];
                    charSequence = charSequence7;
                    charSequence2 = charSequenceArr[2];
                }
            }
            CharSequence charSequence72 = charSequenceArr[0];
            charSequence5 = charSequenceArr[1];
            charSequence = charSequence72;
            charSequence2 = charSequenceArr[2];
        }
        return new C11262H(str, charSequence, charSequence5, charSequence2, bitmap2, c4665p.f18221m, bundle, c4662m.f18125f.f18089a);
    }

    /* renamed from: h */
    public static C4662M m18348h(String str, C11263I c11263i, int i8) {
        C4658I c4658i;
        C4644B c4644b = new C4644B();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        List list = Collections.EMPTY_LIST;
        C8354n0 c8354n02 = C8354n0.f35980q;
        C4652F c4652f = new C4652F();
        C4658I c4658i2 = C4658I.f18085d;
        if (str == null) {
            str = null;
        }
        CharSequence charSequence = c11263i.f47900m.getCharSequence("android.media.metadata.MEDIA_URI");
        String charSequence2 = charSequence != null ? charSequence.toString() : null;
        if (charSequence2 != null) {
            C6062z c6062z = new C6062z(14, false);
            c6062z.f24121n = Uri.parse(charSequence2);
            c4658i = new C4658I(c6062z);
        } else {
            c4658i = c4658i2;
        }
        C4665P m18351k = m18351k(c11263i, i8);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C4648D c4648d = new C4648D(c4644b);
        C4654G c4654g = new C4654G(c4652f);
        if (m18351k == null) {
            m18351k = C4665P.f18163K;
        }
        return new C4662M(str2, c4648d, null, c4654g, m18351k, c4658i);
    }

    /* renamed from: i */
    public static C4662M m18349i(C11262H c11262h) {
        boolean z8 = false;
        c11262h.getClass();
        C4644B c4644b = new C4644B();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        List list = Collections.EMPTY_LIST;
        C4652F c4652f = new C4652F();
        C4658I c4658i = C4658I.f18085d;
        String str = c11262h.f47889m;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C6062z c6062z = new C6062z(14, z8);
        c6062z.f24121n = c11262h.f47896t;
        C4658I c4658i2 = new C4658I(c6062z);
        C4665P m18350j = m18350j(c11262h, 0);
        C4648D c4648d = new C4648D(c4644b);
        C4654G c4654g = new C4654G(c4652f);
        if (m18350j == null) {
            m18350j = C4665P.f18163K;
        }
        return new C4662M(str2, c4648d, null, c4654g, m18350j, c4658i2);
    }

    /* renamed from: j */
    public static C4665P m18350j(C11262H c11262h, int i8) {
        C11283b0 c11283b0;
        byte[] bArr;
        if (c11262h == null) {
            return C4665P.f18163K;
        }
        C4664O c4664o = new C4664O();
        c4664o.f18142f = c11262h.f47891o;
        c4664o.f18143g = c11262h.f47892p;
        c4664o.f18149m = c11262h.f47894r;
        switch (i8) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                c11283b0 = new C11283b0(i8, -1.0f);
                break;
            default:
                c11283b0 = null;
                break;
        }
        c4664o.f18145i = m18355o(c11283b0);
        Bitmap bitmap = c11262h.f47893q;
        if (bitmap != null) {
            try {
                bArr = m18342b(bitmap);
            } catch (IOException e3) {
                AbstractC5622e.m9365l("LegacyConversions", "Failed to convert iconBitmap to artworkData", e3);
                bArr = null;
            }
            c4664o.m7719b(bArr, 3);
        }
        Bundle bundle = c11262h.f47895s;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            c4664o.f18152p = Integer.valueOf(m18346f(bundle2.getLong("android.media.extra.BT_FOLDER_TYPE")));
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        c4664o.f18153q = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            c4664o.f18134G = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            c4664o.f18136I = AbstractC8318Q.m13922p(AbstractC8318Q.m13922p(stringArrayList));
        }
        CharSequence charSequence = c11262h.f47890n;
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            c4664o.f18137a = charSequence;
        } else {
            c4664o.f18137a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            c4664o.f18141e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            c4664o.f18135H = bundle2;
        }
        c4664o.f18154r = Boolean.TRUE;
        return new C4665P(c4664o);
    }

    /* renamed from: k */
    public static C4665P m18351k(C11263I c11263i, int i8) {
        CharSequence charSequence;
        CharSequence charSequence2;
        C11283b0 c11283b0;
        C11283b0 c11283b02;
        C11283b0 c11283b03;
        String str;
        if (c11263i == null) {
            return C4665P.f18163K;
        }
        C4664O c4664o = new C4664O();
        Bundle bundle = c11263i.f47900m;
        CharSequence charSequence3 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        int i9 = 0;
        if (charSequence3 != null) {
            charSequence2 = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
            charSequence = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i10 = 0;
            int i11 = 0;
            while (i10 < 3) {
                String[] strArr = C11263I.f47899p;
                if (i11 >= strArr.length) {
                    break;
                }
                int i12 = i11 + 1;
                CharSequence charSequence4 = bundle.getCharSequence(strArr[i11]);
                if (!TextUtils.isEmpty(charSequence4)) {
                    charSequenceArr[i10] = charSequence4;
                    i10++;
                }
                i11 = i12;
            }
            CharSequence charSequence5 = charSequenceArr[0];
            CharSequence charSequence6 = charSequenceArr[1];
            charSequence = charSequenceArr[2];
            charSequence3 = charSequence5;
            charSequence2 = charSequence6;
        }
        CharSequence charSequence7 = bundle.getCharSequence("android.media.metadata.TITLE");
        if (charSequence7 == null) {
            charSequence7 = charSequence3;
        }
        c4664o.f18137a = charSequence7;
        c4664o.f18141e = charSequence3;
        c4664o.f18142f = charSequence2;
        c4664o.f18143g = charSequence;
        c4664o.f18138b = bundle.getCharSequence("android.media.metadata.ARTIST");
        c4664o.f18139c = bundle.getCharSequence("android.media.metadata.ALBUM");
        c4664o.f18140d = bundle.getCharSequence("android.media.metadata.ALBUM_ARTIST");
        Bitmap bitmap = null;
        try {
            c11283b0 = C11283b0.m18526a(bundle.getParcelable("android.media.metadata.RATING"));
        } catch (Exception e3) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e3);
            c11283b0 = null;
        }
        c4664o.f18146j = m18355o(c11283b0);
        if (bundle.containsKey("android.media.metadata.DURATION")) {
            long m18480a = c11263i.m18480a("android.media.metadata.DURATION");
            if (m18480a >= 0) {
                c4664o.m7720c(Long.valueOf(m18480a));
            }
        }
        try {
            c11283b02 = C11283b0.m18526a(bundle.getParcelable("android.media.metadata.USER_RATING"));
        } catch (Exception e8) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e8);
            c11283b02 = null;
        }
        AbstractC4686f0 m18355o = m18355o(c11283b02);
        if (m18355o != null) {
            c4664o.f18145i = m18355o;
        } else {
            switch (i8) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    c11283b03 = new C11283b0(i8, -1.0f);
                    break;
                default:
                    c11283b03 = null;
                    break;
            }
            c4664o.f18145i = m18355o(c11283b03);
        }
        if (bundle.containsKey("android.media.metadata.YEAR")) {
            c4664o.f18155s = Integer.valueOf((int) c11263i.m18480a("android.media.metadata.YEAR"));
        }
        String[] strArr2 = {"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI"};
        int i13 = 0;
        while (true) {
            if (i13 < 3) {
                String str2 = strArr2[i13];
                if (bundle.containsKey(str2)) {
                    CharSequence charSequence8 = bundle.getCharSequence(str2);
                    if (charSequence8 != null) {
                        str = charSequence8.toString();
                    }
                } else {
                    i13++;
                }
            }
        }
        str = null;
        if (str != null) {
            c4664o.f18149m = Uri.parse(str);
        }
        String[] strArr3 = {"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART", "android.media.metadata.ART"};
        while (true) {
            if (i9 < 3) {
                String str3 = strArr3[i9];
                if (bundle.containsKey(str3)) {
                    try {
                        bitmap = (Bitmap) bundle.getParcelable(str3);
                    } catch (Exception e9) {
                        Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e9);
                    }
                } else {
                    i9++;
                }
            }
        }
        if (bitmap != null) {
            try {
                c4664o.m7719b(m18342b(bitmap), 3);
            } catch (IOException e10) {
                AbstractC5622e.m9365l("LegacyConversions", "Failed to convert artworkBitmap to artworkData", e10);
            }
        }
        boolean containsKey = bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE");
        c4664o.f18153q = Boolean.valueOf(containsKey);
        if (containsKey) {
            c4664o.f18152p = Integer.valueOf(m18346f(c11263i.m18480a("android.media.metadata.BT_FOLDER_TYPE")));
        }
        if (bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            c4664o.f18134G = Integer.valueOf((int) c11263i.m18480a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
        }
        c4664o.f18154r = Boolean.TRUE;
        Bundle bundle2 = new Bundle(bundle);
        AbstractC8303B0 it = f47276a.iterator();
        while (it.hasNext()) {
            bundle2.remove((String) it.next());
        }
        if (!bundle2.isEmpty()) {
            c4664o.f18135H = bundle2;
        }
        return new C4665P(c4664o);
    }

    /* renamed from: l */
    public static C11263I m18352l(C4665P c4665p, String str, Uri uri, long j8, Bitmap bitmap) {
        Long l8;
        C6030c c6030c = new C6030c(2);
        c6030c.m9912d("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = c4665p.f18209a;
        if (charSequence != null) {
            c6030c.m9913e(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = c4665p.f18213e;
        if (charSequence2 != null) {
            c6030c.m9913e(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = c4665p.f18214f;
        if (charSequence3 != null) {
            c6030c.m9913e(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = c4665p.f18215g;
        if (charSequence4 != null) {
            c6030c.m9913e(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = c4665p.f18210b;
        if (charSequence5 != null) {
            c6030c.m9913e(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = c4665p.f18211c;
        if (charSequence6 != null) {
            c6030c.m9913e(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = c4665p.f18212d;
        if (charSequence7 != null) {
            c6030c.m9913e(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (c4665p.f18228t != null) {
            c6030c.m9910b(r4.intValue(), "android.media.metadata.YEAR");
        }
        if (uri != null) {
            c6030c.m9912d("android.media.metadata.MEDIA_URI", uri.toString());
        }
        Uri uri2 = c4665p.f18221m;
        if (uri2 != null) {
            c6030c.m9912d("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            c6030c.m9912d("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            c6030c.m9912d("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            c6030c.m9909a("android.media.metadata.DISPLAY_ICON", bitmap);
            c6030c.m9909a("android.media.metadata.ALBUM_ART", bitmap);
        }
        Integer num = c4665p.f18224p;
        if (num != null && num.intValue() != -1) {
            c6030c.m9910b(m18345e(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j8 == -9223372036854775807L && (l8 = c4665p.f18216h) != null) {
            j8 = l8.longValue();
        }
        if (j8 == -9223372036854775807L) {
            j8 = -1;
        }
        c6030c.m9910b(j8, "android.media.metadata.DURATION");
        C11283b0 m18356p = m18356p(c4665p.f18217i);
        if (m18356p != null) {
            c6030c.m9911c("android.media.metadata.USER_RATING", m18356p);
        }
        C11283b0 m18356p2 = m18356p(c4665p.f18218j);
        if (m18356p2 != null) {
            c6030c.m9911c("android.media.metadata.RATING", m18356p2);
        }
        if (c4665p.f18206H != null) {
            c6030c.m9910b(r4.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        Bundle bundle = c4665p.f18207I;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    c6030c.m9913e((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    c6030c.m9910b(((Number) obj).longValue(), str2);
                }
            }
        }
        return new C11263I(c6030c.f24044b);
    }

    /* renamed from: m */
    public static C4672X m18353m(C11281a0 c11281a0, Context context) {
        if (c11281a0 == null || c11281a0.f47951m != 7) {
            return null;
        }
        int i8 = c11281a0.f47956r;
        CharSequence charSequence = c11281a0.f47957s;
        if (charSequence == null) {
            charSequence = m18363w(context, m18358r(i8));
        }
        String charSequence2 = charSequence != null ? charSequence.toString() : null;
        int m18358r = m18358r(i8);
        int i9 = m18358r != -5 ? m18358r != -1 ? m18358r : 1000 : 2000;
        Bundle bundle = c11281a0.f47961w;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new C4672X(charSequence2, null, i9, bundle, SystemClock.elapsedRealtime());
    }

    /* renamed from: n */
    public static int m18354n(int i8) {
        if (i8 == 0) {
            return 0;
        }
        int i9 = 1;
        if (i8 != 1) {
            i9 = 2;
            if (i8 != 2) {
                AbstractC5622e.m9364k("LegacyConversions", "Unrecognized RepeatMode: " + i8 + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i9;
    }

    /* renamed from: o */
    public static AbstractC4686f0 m18355o(C11283b0 c11283b0) {
        if (c11283b0 == null) {
            return null;
        }
        float f8 = c11283b0.f47964n;
        int i8 = c11283b0.f47963m;
        switch (i8) {
            case 1:
                if (c11283b0.m18530c()) {
                    return new C4721x(i8 == 1 && f8 == 1.0f);
                }
                return new C4721x();
            case 2:
                if (c11283b0.m18530c()) {
                    return new C4696k0(i8 == 2 && f8 == 1.0f);
                }
                return new C4696k0();
            case 3:
                return c11283b0.m18530c() ? new C4690h0(3, c11283b0.m18529b()) : new C4690h0(3);
            case 4:
                return c11283b0.m18530c() ? new C4690h0(4, c11283b0.m18529b()) : new C4690h0(4);
            case 5:
                return c11283b0.m18530c() ? new C4690h0(5, c11283b0.m18529b()) : new C4690h0(5);
            case 6:
                if (!c11283b0.m18530c()) {
                    return new C4671W();
                }
                if (i8 != 6 || !c11283b0.m18530c()) {
                    f8 = -1.0f;
                }
                return new C4671W(f8);
            default:
                return null;
        }
    }

    /* renamed from: p */
    public static C11283b0 m18356p(AbstractC4686f0 abstractC4686f0) {
        if (abstractC4686f0 != null) {
            int m18362v = m18362v(abstractC4686f0);
            if (!abstractC4686f0.mo7746b()) {
                switch (m18362v) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new C11283b0(m18362v, -1.0f);
                    default:
                        return null;
                }
            }
            switch (m18362v) {
                case 1:
                    return new C11283b0(1, ((C4721x) abstractC4686f0).f18705c ? 1.0f : 0.0f);
                case 2:
                    return new C11283b0(2, ((C4696k0) abstractC4686f0).f18383c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return C11283b0.m18528e(m18362v, ((C4690h0) abstractC4686f0).f18357c);
                case 6:
                    return C11283b0.m18527d(((C4671W) abstractC4686f0).f18245b);
            }
        }
        return null;
    }

    /* renamed from: q */
    public static int m18357q(int i8) {
        if (i8 == -1 || i8 == 0) {
            return 0;
        }
        int i9 = 1;
        if (i8 != 1) {
            i9 = 2;
            if (i8 != 2 && i8 != 3) {
                AbstractC5622e.m9364k("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i8 + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i9;
    }

    /* renamed from: r */
    public static int m18358r(int i8) {
        switch (i8) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return -102;
            case 4:
                return -103;
            case 5:
                return -104;
            case 6:
                return -105;
            case 7:
                return -106;
            case 8:
                return -110;
            case 9:
                return -107;
            case 10:
                return 1;
            case 11:
                return -109;
            default:
                return -1;
        }
    }

    /* renamed from: s */
    public static boolean m18359s(int i8) {
        if (i8 == -1 || i8 == 0) {
            return false;
        }
        if (i8 == 1 || i8 == 2) {
            return true;
        }
        throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unrecognized ShuffleMode: "));
    }

    /* renamed from: t */
    public static void m18360t(InterfaceFutureC10167G interfaceFutureC10167G) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z8 = false;
        long j8 = 3000;
        while (true) {
            try {
                try {
                    interfaceFutureC10167G.get(j8, TimeUnit.MILLISECONDS);
                    if (z8) {
                        return;
                    } else {
                        return;
                    }
                } catch (InterruptedException unused) {
                    z8 = true;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    if (elapsedRealtime2 >= 3000) {
                        throw new TimeoutException();
                    }
                    j8 = 3000 - elapsedRealtime2;
                }
            } finally {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* renamed from: u */
    public static int m18361u(C4681d c4681d) {
        C10375b c11282b = Build.VERSION.SDK_INT >= 26 ? new C11282b(18) : new C10375b(18);
        int i8 = c4681d.f18308a;
        AudioAttributes.Builder builder = (AudioAttributes.Builder) c11282b.f44270n;
        builder.setContentType(i8);
        builder.setFlags(c4681d.f18309b);
        c11282b.mo16632c0(c4681d.f18310c);
        C11280a mo16614I = c11282b.mo16614I();
        int i9 = mo16614I.f47950b;
        if (i9 == -1) {
            AudioAttributes audioAttributes = mo16614I.f47949a;
            audioAttributes.getClass();
            int flags = audioAttributes.getFlags();
            AudioAttributes audioAttributes2 = mo16614I.f47949a;
            audioAttributes2.getClass();
            int usage = audioAttributes2.getUsage();
            if ((flags & 1) != 1) {
                if ((flags & 4) != 4) {
                    switch (usage) {
                        case 2:
                            i9 = 0;
                            break;
                        case 3:
                            i9 = 8;
                            break;
                        case 4:
                            i9 = 4;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i9 = 5;
                            break;
                        case 6:
                            i9 = 2;
                            break;
                        case 11:
                            i9 = 10;
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        default:
                            i9 = 3;
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            i9 = 1;
                            break;
                    }
                } else {
                    i9 = 6;
                }
            } else {
                i9 = 7;
            }
        }
        if (i9 == Integer.MIN_VALUE) {
            return 3;
        }
        return i9;
    }

    /* renamed from: v */
    public static int m18362v(AbstractC4686f0 abstractC4686f0) {
        if (abstractC4686f0 instanceof C4721x) {
            return 1;
        }
        if (abstractC4686f0 instanceof C4696k0) {
            return 2;
        }
        if (!(abstractC4686f0 instanceof C4690h0)) {
            return abstractC4686f0 instanceof C4671W ? 6 : 0;
        }
        int i8 = ((C4690h0) abstractC4686f0).f18356b;
        int i9 = 3;
        if (i8 != 3) {
            i9 = 4;
            if (i8 != 4) {
                i9 = 5;
                if (i8 != 5) {
                    return 0;
                }
            }
        }
        return i9;
    }

    /* renamed from: w */
    public static String m18363w(Context context, int i8) {
        if (i8 == -100) {
            return context.getString(R.string.error_message_disconnected);
        }
        if (i8 == 1) {
            return context.getString(R.string.error_message_info_cancelled);
        }
        if (i8 == -6) {
            return context.getString(R.string.error_message_not_supported);
        }
        if (i8 == -5) {
            return context.getString(R.string.error_message_io);
        }
        if (i8 == -4) {
            return context.getString(R.string.error_message_permission_denied);
        }
        if (i8 == -3) {
            return context.getString(R.string.error_message_bad_value);
        }
        if (i8 == -2) {
            return context.getString(R.string.error_message_invalid_state);
        }
        switch (i8) {
            case -110:
                return context.getString(R.string.error_message_content_already_playing);
            case -109:
                return context.getString(R.string.error_message_end_of_playlist);
            case -108:
                return context.getString(R.string.error_message_setup_required);
            case -107:
                return context.getString(R.string.error_message_skip_limit_reached);
            case -106:
                return context.getString(R.string.error_message_not_available_in_region);
            case -105:
                return context.getString(R.string.error_message_parental_control_restricted);
            case -104:
                return context.getString(R.string.error_message_concurrent_stream_limit);
            case -103:
                return context.getString(R.string.error_message_premium_account_required);
            case -102:
                return context.getString(R.string.error_message_authentication_expired);
            default:
                return context.getString(R.string.error_message_fallback);
        }
    }

    /* renamed from: x */
    public static boolean m18364x(long j8, long j9) {
        return (j8 & j9) != 0;
    }
}
