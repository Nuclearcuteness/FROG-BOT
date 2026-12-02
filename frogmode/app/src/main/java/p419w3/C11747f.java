package p419w3;

import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.frogmode.skeleton.R;
import java.util.Locale;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p199X1.AbstractC5617G;

/* renamed from: w3.f */
/* loaded from: classes3.dex */
public final class C11747f implements InterfaceC11737L {

    /* renamed from: a */
    public final Resources f49744a;

    public C11747f(Resources resources) {
        resources.getClass();
        this.f49744a = resources;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m18966a(C4711s c4711s) {
        String str;
        String m18969d;
        Locale locale;
        Locale.Category unused;
        String str2 = c4711s.f18554d;
        if (!TextUtils.isEmpty(str2) && !"und".equals(str2)) {
            Locale forLanguageTag = Locale.forLanguageTag(str2);
            String str3 = AbstractC5617G.f22445a;
            if (Build.VERSION.SDK_INT >= 24) {
                unused = Locale.Category.DISPLAY;
                locale = Locale.getDefault(Locale.Category.DISPLAY);
            } else {
                locale = Locale.getDefault();
            }
            str = forLanguageTag.getDisplayName(locale);
            if (!TextUtils.isEmpty(str)) {
                try {
                    int offsetByCodePoints = str.offsetByCodePoints(0, 1);
                    str = str.substring(0, offsetByCodePoints).toUpperCase(locale) + str.substring(offsetByCodePoints);
                } catch (IndexOutOfBoundsException unused2) {
                }
                m18969d = m18969d(str, m18967b(c4711s));
                if (TextUtils.isEmpty(m18969d)) {
                    return m18969d;
                }
                String str4 = c4711s.f18552b;
                return TextUtils.isEmpty(str4) ? "" : str4;
            }
        }
        str = "";
        m18969d = m18969d(str, m18967b(c4711s));
        if (TextUtils.isEmpty(m18969d)) {
        }
    }

    /* renamed from: b */
    public final String m18967b(C4711s c4711s) {
        int i8 = c4711s.f18556f & 2;
        Resources resources = this.f49744a;
        String string = i8 != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        int i9 = c4711s.f18556f;
        if ((i9 & 4) != 0) {
            string = m18969d(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i9 & 8) != 0) {
            string = m18969d(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i9 & 1088) != 0 ? m18969d(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    /* renamed from: c */
    public final String m18968c(C4711s c4711s) {
        String m18966a;
        int m7734i = AbstractC4668T.m7734i(c4711s.f18564n);
        int i8 = c4711s.f18540F;
        int i9 = c4711s.f18572v;
        int i10 = c4711s.f18571u;
        if (m7734i == -1) {
            String str = c4711s.f18561k;
            if (AbstractC4668T.m7736k(str) == null) {
                if (AbstractC4668T.m7727b(str) == null) {
                    if (i10 == -1 && i9 == -1) {
                        if (i8 == -1 && c4711s.f18541G == -1) {
                            m7734i = -1;
                        }
                    }
                }
                m7734i = 1;
            }
            m7734i = 2;
        }
        Resources resources = this.f49744a;
        int i11 = c4711s.f18560j;
        if (m7734i == 2) {
            m18966a = m18969d(m18967b(c4711s), (i10 == -1 || i9 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i10), Integer.valueOf(i9)), i11 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i11 / 1000000.0f)) : "");
        } else if (m7734i == 1) {
            m18966a = m18969d(m18966a(c4711s), (i8 == -1 || i8 < 1) ? "" : i8 != 1 ? i8 != 2 ? (i8 == 6 || i8 == 7) ? resources.getString(R.string.exo_track_surround_5_point_1) : i8 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1) : resources.getString(R.string.exo_track_stereo) : resources.getString(R.string.exo_track_mono), i11 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i11 / 1000000.0f)) : "");
        } else {
            m18966a = m18966a(c4711s);
        }
        if (!m18966a.isEmpty()) {
            return m18966a;
        }
        String str2 = c4711s.f18554d;
        return (str2 == null || str2.trim().isEmpty()) ? resources.getString(R.string.exo_track_unknown) : resources.getString(R.string.exo_track_unknown_name, str2);
    }

    /* renamed from: d */
    public final String m18969d(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (!str2.isEmpty()) {
                str = TextUtils.isEmpty(str) ? str2 : this.f49744a.getString(R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }
}
