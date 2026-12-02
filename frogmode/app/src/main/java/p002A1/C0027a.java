package p002A1;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0203L;
import p021C3.InterfaceC0452d;
import p050F6.AbstractC1149r;
import p050F6.C1134c;
import p081J3.C1902a;
import p081J3.InterfaceC1903b;
import p081J3.InterfaceC1904c;
import p090K3.C1990g;
import p093K6.InterfaceC2722i;
import p100L4.C2917m;
import p100L4.EnumC2935s;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p136P7.C3588j;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.EnumC12471E;

/* renamed from: A1.a */
/* loaded from: classes.dex */
public class C0027a implements InterfaceC0452d, InterfaceC2722i, InterfaceC1903b {

    /* renamed from: n */
    public static C0027a f48n;

    /* renamed from: m */
    public final /* synthetic */ int f49m;

    public /* synthetic */ C0027a(int i8) {
        this.f49m = i8;
    }

    /* renamed from: b */
    public static final int m23b(int i8, int i9) {
        List list = C2917m.f10524l;
        return (i8 & 16777215) | (((AbstractC3487a.m6301E(i9, 0, 100) * 255) / 100) << 24);
    }

    /* renamed from: c */
    public static final String m24c(int i8, int i9) {
        List list = C2917m.f10524l;
        String format = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(AbstractC3487a.m6301E(i9, 0, 100) / 100.0d)}, 1));
        StringBuilder m517r = AbstractC0203L.m517r((i8 >> 16) & 255, (i8 >> 8) & 255, "rgba(", ", ", ", ");
        m517r.append(i8 & 255);
        m517r.append(", ");
        m517r.append(format);
        m517r.append(")");
        return m517r.toString();
    }

    /* renamed from: d */
    public static final C12476J m25d(C12476J c12476j) {
        if ((c12476j != null ? c12476j.f52606s : null) == null) {
            return c12476j;
        }
        C12475I m19740i = c12476j.m19740i();
        m19740i.f52593g = null;
        return m19740i.m19735a();
    }

    /* renamed from: f */
    public static ArrayList m26f(List list) {
        AbstractC5444k.m9028h(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EnumC12471E) obj) != EnumC12471E.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            arrayList2.add(((EnumC12471E) obj2).f52578m);
        }
        return arrayList2;
    }

    /* renamed from: g */
    public static byte[] m27g(List list) {
        AbstractC5444k.m9028h(list, "protocols");
        C3588j c3588j = new C3588j();
        ArrayList m26f = m26f(list);
        int size = m26f.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m26f.get(i8);
            i8++;
            String str = (String) obj;
            c3588j.m6657Z(str.length());
            c3588j.m6666f0(str);
        }
        return c3588j.m6640A(c3588j.f12991n);
    }

    /* renamed from: h */
    public static EnumC2935s m28h(String str) {
        Object obj;
        C3208b c3208b = EnumC2935s.f10604s;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2935s) obj).f10605m.equals(str)) {
                break;
            }
        }
        EnumC2935s enumC2935s = (EnumC2935s) obj;
        return enumC2935s == null ? EnumC2935s.f10602q : enumC2935s;
    }

    /* renamed from: k */
    public static boolean m29k() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    /* renamed from: l */
    public static boolean m30l(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    @Override // p081J3.InterfaceC1903b
    /* renamed from: a */
    public InterfaceC1904c mo33a(C1902a c1902a) {
        return new C1990g(c1902a.f6877a, c1902a.f6878b, c1902a.f6879c, c1902a.f6880d, c1902a.f6881e);
    }

    @Override // p021C3.InterfaceC0452d
    /* renamed from: e */
    public void mo34e(int i8, Serializable serializable) {
        String str;
        switch (this.f49m) {
            case 1:
                break;
            default:
                switch (i8) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i8 != 6 && i8 != 7 && i8 != 8) {
                    Log.d("ProfileInstaller", str);
                    break;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                    break;
                }
                break;
        }
    }

    @Override // p021C3.InterfaceC0452d
    /* renamed from: i */
    public void mo35i() {
        switch (this.f49m) {
            case 1:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    /* renamed from: j */
    public Signature[] mo36j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* renamed from: m */
    private final void m31m() {
    }

    /* renamed from: n */
    private final void m32n(int i8, Serializable serializable) {
    }
}
