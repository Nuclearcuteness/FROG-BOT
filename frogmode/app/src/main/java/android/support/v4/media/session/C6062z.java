package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Typeface;
import android.location.LocationManager;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.MediaMetadata;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractServiceC6233z;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.RunnableC6200X;
import androidx.recyclerview.widget.RecyclerView;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.cast.AbstractC6753u;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;
import p003A2.C0033C0;
import p003A2.C0061c;
import p003A2.C0066e0;
import p007A7.C0177a;
import p007A7.C0179c;
import p008B.AbstractC0203L;
import p028D1.C0548t;
import p038E3.AbstractC0762X;
import p038E3.C0767b;
import p038E3.C0796y;
import p040E5.C0872H;
import p040E5.C0881i;
import p040E5.C0888p;
import p040E5.InterfaceC0878f;
import p041E6.C0911j;
import p042E7.C0937j;
import p049F5.C1092H;
import p050F6.AbstractC1124F;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1127I;
import p050F6.C1157z;
import p058G5.C1305h;
import p072I2.C1740l;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1746r;
import p083J5.AbstractC1929a;
import p083J5.C1934f;
import p083J5.C1951w;
import p091K4.C2171M9;
import p091K4.C2255Sa;
import p091K4.C2269Ta;
import p091K4.C2282Ua;
import p091K4.C2295Va;
import p091K4.C2385c7;
import p091K4.C2689y3;
import p093K6.C2715b;
import p095L.C2770w;
import p101L5.C2961c;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p118N5.C3189i;
import p118N5.InterfaceC3191k;
import p125O4.AbstractC3268E1;
import p125O4.AbstractC3369d0;
import p125O4.C3288J1;
import p125O4.C3292K1;
import p125O4.C3343X1;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p134P5.AbstractC3556s;
import p136P7.InterfaceC3590l;
import p153R7.AbstractC4002a;
import p156S1.AbstractC4039a;
import p159S4.C4115U0;
import p164T1.C4482l;
import p169T7.AbstractC4587d;
import p172U1.AbstractC4668T;
import p172U1.C4662M;
import p172U1.C4711s;
import p172U1.C4719w;
import p172U1.C4726z0;
import p172U1.InterfaceC4669U;
import p172U1.InterfaceC4717v;
import p174U3.AbstractC4759u;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p180V0.InterfaceC4851F;
import p181V1.C4890m;
import p181V1.InterfaceC4885h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p187V7.AbstractC5062n;
import p187V7.AbstractC5064p;
import p187V7.AbstractC5065q;
import p187V7.C5055g;
import p187V7.C5060l;
import p187V7.C5067s;
import p187V7.C5072x;
import p188W.AbstractC5147m;
import p193W4.AbstractC5275J0;
import p193W4.C5253C;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.C5611A;
import p205X7.InterfaceC5698u;
import p225a2.InterfaceC5884h;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p270f2.C7103O;
import p270f2.C7115a0;
import p270f2.C7124f;
import p270f2.C7126g;
import p270f2.C7144p;
import p270f2.C7147q0;
import p270f2.InterfaceC7098J;
import p270f2.InterfaceC7099K;
import p270f2.InterfaceC7100L;
import p277g0.C7368u;
import p283g6.C7516d;
import p293h7.C7691l;
import p297i2.C7748D;
import p297i2.C7774x;
import p297i2.C7775y;
import p297i2.C7776z;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p303j.C8853A;
import p304j$.util.Objects;
import p304j$.util.concurrent.ConcurrentHashMap;
import p320k5.C9132P2;
import p349o.AbstractC10303E;
import p394t1.AbstractC10914J;
import p403u3.C11272S;
import p411v3.C11478N;
import p411v3.InterfaceC11489Z;
import p411v3.InterfaceC11494c;
import p423w7.AbstractC11858o;
import p423w7.C11869z;
import p436y3.AbstractC12107s;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12476J;
import p449z7.C12504y;
import p449z7.C12505z;
import p449z7.InterfaceC12489j;
import p449z7.InterfaceC12497r;

/* renamed from: android.support.v4.media.session.z */
/* loaded from: classes3.dex */
public class C6062z implements InterfaceC3191k, InterfaceC5698u, InterfaceC12489j, InterfaceC7098J, InterfaceC7099K, InterfaceC11494c {

    /* renamed from: q */
    public static int f24118q;

    /* renamed from: r */
    public static C6062z f24119r;

    /* renamed from: m */
    public final /* synthetic */ int f24120m;

    /* renamed from: n */
    public Object f24121n;

    /* renamed from: o */
    public Object f24122o;

    /* renamed from: p */
    public Object f24123p;

    public /* synthetic */ C6062z(int i8, boolean z8) {
        this.f24120m = i8;
    }

    /* renamed from: C */
    public static void m10065C(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(C6062z.class.getClassLoader());
        }
    }

    /* renamed from: U */
    public static C6062z m10066U(AbstractC5065q abstractC5065q, C4806a c4806a) {
        C5055g m7183y = AbstractC4002a.m7183y(abstractC5065q);
        m7183y.getClass();
        if (!m7183y.f20466o) {
            return new C6062z(abstractC5065q, c4806a, m7183y, 15);
        }
        C5067s c5067s = new C5067s(abstractC5065q, c4806a, m7183y, 15);
        c5067s.f20505s = false;
        while (abstractC5065q != null) {
            if ((abstractC5065q instanceof C5060l) && ((C5060l) abstractC5065q).f20478p.m9048c(64)) {
                c5067s.f20505s = true;
                return c5067s;
            }
            abstractC5065q = abstractC5065q.f20497m;
        }
        return c5067s;
    }

    /* renamed from: a */
    public static Long m10067a(C2715b c2715b, Object obj, Object obj2) {
        return (Long) c2715b.mo3i(obj, obj2);
    }

    /* renamed from: b0 */
    public static final C0911j m10068b0(JSONObject jSONObject, String str) {
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            return null;
        }
        double optDouble = optJSONObject.optDouble("start");
        double optDouble2 = optJSONObject.optDouble("end");
        if (Math.abs(optDouble) > Double.MAX_VALUE || optDouble < 0.0d || Math.abs(optDouble2) > Double.MAX_VALUE || optDouble2 <= optDouble) {
            return null;
        }
        return new C0911j(Double.valueOf(optDouble), Double.valueOf(optDouble2));
    }

    /* renamed from: e0 */
    public static Bundle m10069e0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        m10065C(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: A */
    public void mo808A(C4719w c4719w) {
        ((C7147q0) this.f24123p).m12480f(new C7124f(this, 0, c4719w), true);
    }

    /* renamed from: B */
    public void m10070B(C8354n0 c8354n0, C4719w c4719w) {
        C6062z c6062z = this;
        C8354n0 c8354n02 = c8354n0;
        if (((C4115U0) c6062z.f24123p) == null) {
            try {
                C4115U0 c4115u0 = new C4115U0((Context) c6062z.f24121n, "shaders/vertex_shader_transformation_es2.glsl", "shaders/fragment_shader_alpha_scale_es2.glsl");
                c6062z.f24123p = c4115u0;
                c4115u0.m7321y(AbstractC5619b.m9349v());
                ((C4115U0) c6062z.f24123p).m7297A("uTexTransformationMatrix", AbstractC5619b.m9334g());
            } catch (IOException e3) {
                throw new C4726z0(e3);
            }
        }
        int i8 = c4719w.f18690b;
        int i9 = c4719w.f18691c;
        int i10 = c4719w.f18692d;
        AbstractC5619b.m9343p(i8, i9, i10);
        C5611A c5611a = new C5611A(i9, i10);
        C7115a0 c7115a0 = (C7115a0) c6062z.f24122o;
        c7115a0.f28633j = c5611a;
        AbstractC5619b.m9333f();
        C4115U0 c4115u02 = (C4115U0) c6062z.f24123p;
        c4115u02.getClass();
        GLES20.glUseProgram(c4115u02.f15182n);
        AbstractC5619b.m9331d();
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        AbstractC5619b.m9331d();
        int i11 = c8354n02.f35982p - 1;
        while (i11 >= 0) {
            C7144p c7144p = (C7144p) c8354n02.get(i11);
            C4115U0 c4115u03 = (C4115U0) c6062z.f24123p;
            c4115u03.getClass();
            C4719w c4719w2 = c7144p.f28740b.f28710a;
            c4115u03.m7300D(c4719w2.f18689a, 0, "uTexSampler");
            C5611A c5611a2 = new C5611A(c4719w2.f18691c, c4719w2.f18692d);
            float[] fArr = c7115a0.f28625b;
            Matrix.setIdentityM(fArr, 0);
            float[] fArr2 = c7115a0.f28624a;
            Matrix.setIdentityM(fArr2, 0);
            float[] fArr3 = c7115a0.f28628e;
            Matrix.setIdentityM(fArr3, 0);
            float[] fArr4 = c7115a0.f28626c;
            Matrix.setIdentityM(fArr4, 0);
            float[] fArr5 = c7115a0.f28627d;
            Matrix.setIdentityM(fArr5, 0);
            Matrix.setIdentityM(c7115a0.f28629f, 0);
            float[] fArr6 = c7115a0.f28630g;
            Matrix.setIdentityM(fArr6, 0);
            float[] fArr7 = c7115a0.f28631h;
            Matrix.setIdentityM(fArr7, 0);
            float[] fArr8 = c7115a0.f28632i;
            Matrix.setIdentityM(fArr8, 0);
            Pair pair = InterfaceC4669U.f18239a;
            Matrix.translateM(fArr2, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            AbstractC3489c.m6427G(c7115a0.f28633j);
            float f8 = c5611a2.f22433a;
            C5611A c5611a3 = c7115a0.f28633j;
            float f9 = c5611a2.f22434b;
            Matrix.scaleM(fArr, 0, f8 / c5611a3.f22433a, f9 / c5611a3.f22434b, 1.0f);
            Pair pair2 = InterfaceC4669U.f18241c;
            Matrix.scaleM(fArr4, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            Matrix.invertM(fArr5, 0, fArr4, 0);
            Pair pair3 = InterfaceC4669U.f18240b;
            Matrix.translateM(fArr3, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
            Matrix.rotateM(c7115a0.f28629f, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            Matrix.scaleM(fArr6, 0, f9 / f8, 1.0f, 1.0f);
            Matrix.invertM(fArr7, 0, fArr6, 0);
            float[] fArr9 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr9, 0, fArr9, 0, c7115a0.f28624a, 0);
            float[] fArr10 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, c7115a0.f28625b, 0);
            float[] fArr11 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr11, 0, fArr11, 0, c7115a0.f28626c, 0);
            float[] fArr12 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr12, 0, fArr12, 0, c7115a0.f28628e, 0);
            float[] fArr13 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr13, 0, fArr13, 0, c7115a0.f28627d, 0);
            float[] fArr14 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr14, 0, fArr14, 0, c7115a0.f28630g, 0);
            float[] fArr15 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr15, 0, fArr15, 0, c7115a0.f28629f, 0);
            float[] fArr16 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr16, 0, fArr16, 0, c7115a0.f28631h, 0);
            float[] fArr17 = c7115a0.f28632i;
            Matrix.multiplyMM(fArr17, 0, fArr17, 0, c7115a0.f28626c, 0);
            c4115u03.m7297A("uTransformationMatrix", fArr8);
            c4115u03.m7322z(1.0f, "uAlphaScale");
            c4115u03.m7308j();
            GLES20.glDrawArrays(5, 0, 4);
            AbstractC5619b.m9331d();
            i11--;
            c6062z = this;
            c8354n02 = c8354n0;
        }
        GLES20.glDisable(3042);
        AbstractC5619b.m9331d();
    }

    @Override // p270f2.InterfaceC7099K
    /* renamed from: D */
    public synchronized void mo809D() {
        ((C2385c7) this.f24122o).m4588h();
    }

    /* renamed from: E */
    public View m10071E(int i8) {
        return ((C0796y) this.f24121n).f2857a.getChildAt(m10074H(i8));
    }

    /* renamed from: F */
    public int m10072F() {
        return ((C0796y) this.f24121n).f2857a.getChildCount() - ((ArrayList) this.f24123p).size();
    }

    /* renamed from: G */
    public long m10073G() {
        C1740l c1740l = (C1740l) this.f24123p;
        if (c1740l != null) {
            return c1740l.f6224p;
        }
        return -1L;
    }

    /* renamed from: H */
    public int m10074H(int i8) {
        if (i8 < 0) {
            return -1;
        }
        int childCount = ((C0796y) this.f24121n).f2857a.getChildCount();
        int i9 = i8;
        while (i9 < childCount) {
            C0767b c0767b = (C0767b) this.f24122o;
            int m1745S = i8 - (i9 - c0767b.m1745S(i9));
            if (m1745S == 0) {
                while (c0767b.m1748V(i9)) {
                    i9++;
                }
                return i9;
            }
            i9 += m1745S;
        }
        return -1;
    }

    /* renamed from: I */
    public Typeface m10075I() {
        Object obj = this.f24123p;
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    /* renamed from: J */
    public View m10076J(int i8) {
        return ((C0796y) this.f24121n).f2857a.getChildAt(i8);
    }

    /* renamed from: K */
    public int m10077K() {
        return ((C0796y) this.f24121n).f2857a.getChildCount();
    }

    /* renamed from: L */
    public void m10078L(View view) {
        ((ArrayList) this.f24123p).add(view);
        C0796y c0796y = (C0796y) this.f24121n;
        AbstractC0762X m10724F = RecyclerView.m10724F(view);
        if (m10724F != null) {
            int i8 = m10724F.f2675p;
            View view2 = m10724F.f2660a;
            if (i8 != -1) {
                m10724F.f2674o = i8;
            } else {
                WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                m10724F.f2674o = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = c0796y.f2857a;
            if (recyclerView.m10737I()) {
                m10724F.f2675p = 4;
                recyclerView.f25293C0.add(m10724F);
            } else {
                WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* renamed from: M */
    public void m10079M(int i8) {
        String valueOf;
        C4806a m7964a = ((C4806a) this.f24122o).m7964a('\n');
        C5055g c5055g = (C5055g) this.f24123p;
        int i9 = i8 * c5055g.f20467p;
        int i10 = c5055g.f20468q;
        String[] strArr = AbstractC4814i.f19073a;
        AbstractC4587d.m7624B("width must be >= 0", i9 >= 0);
        AbstractC4587d.m7625C(i10 >= -1);
        if (i10 != -1) {
            i9 = Math.min(i9, i10);
        }
        if (i9 < 21) {
            valueOf = AbstractC4814i.f19073a[i9];
        } else {
            char[] cArr = new char[i9];
            for (int i11 = 0; i11 < i9; i11++) {
                cArr[i11] = ' ';
            }
            valueOf = String.valueOf(cArr);
        }
        m7964a.m7965b(valueOf);
    }

    /* renamed from: N */
    public void m10080N(InterfaceC5884h interfaceC5884h, Uri uri, Map map, long j8, long j9, C0066e0 c0066e0) {
        boolean z8;
        int i8 = 0;
        boolean z9 = true;
        C1740l c1740l = new C1740l(interfaceC5884h, j8, j9);
        this.f24123p = c1740l;
        if (((InterfaceC1743o) this.f24122o) != null) {
            return;
        }
        InterfaceC1743o[] mo192m = ((InterfaceC1746r) this.f24121n).mo192m(uri, map);
        int length = mo192m.length;
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(length, "expectedSize");
        C8315N c8315n = new C8315N(length);
        if (mo192m.length == 1) {
            this.f24122o = mo192m[0];
        } else {
            int length2 = mo192m.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length2) {
                    break;
                }
                InterfaceC1743o interfaceC1743o = mo192m[i9];
                try {
                } catch (EOFException unused) {
                    z8 = ((InterfaceC1743o) this.f24122o) != null || c1740l.f6224p == j8;
                } catch (Throwable th) {
                    if (((InterfaceC1743o) this.f24122o) == null && c1740l.f6224p != j8) {
                        z9 = false;
                    }
                    AbstractC3489c.m6426F(z9);
                    c1740l.f6226r = 0;
                    throw th;
                }
                if (interfaceC1743o.mo331h(c1740l)) {
                    this.f24122o = interfaceC1743o;
                    c1740l.f6226r = 0;
                    break;
                } else {
                    c8315n.m13908e(interfaceC1743o.mo330f());
                    z8 = ((InterfaceC1743o) this.f24122o) != null || c1740l.f6224p == j8;
                    AbstractC3489c.m6426F(z8);
                    c1740l.f6226r = 0;
                    i9++;
                }
            }
            if (((InterfaceC1743o) this.f24122o) == null) {
                String str = "None of the available extractors (" + new C0548t(", ").m1361c(AbstractC8367u.m13974F(new C0061c(i8), AbstractC8318Q.m13923q(mo192m))) + ") could read the stream.";
                uri.getClass();
                C8354n0 m13918i = c8315n.m13918i();
                C0033C0 c0033c0 = new C0033C0(str, null, false, 1);
                AbstractC8318Q.m13922p(m13918i);
                throw c0033c0;
            }
        }
        ((InterfaceC1743o) this.f24122o).mo332i(c0066e0);
    }

    /* renamed from: O */
    public boolean m10081O() {
        if (((InterfaceC4851F) this.f24121n).getValue() != this.f24123p) {
            return true;
        }
        C6062z c6062z = (C6062z) this.f24122o;
        return c6062z != null && c6062z.m10081O();
    }

    /* renamed from: P */
    public List m10082P(JSONObject jSONObject) {
        String optString;
        JSONArray optJSONArray = jSONObject.optJSONArray("sources");
        if (optJSONArray == null) {
            return C1157z.f3959m;
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = m6345m0.iterator();
        while (it.hasNext()) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(((AbstractC1124F) it).mo2221a());
            String m10102o = (optJSONObject == null || (optString = optJSONObject.optString("file")) == null) ? null : m10102o(optString);
            if (m10102o != null) {
                arrayList.add(m10102o);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: Q */
    public void m10083Q(List list, C0888p[] c0888pArr) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            HashMap hashMap = (HashMap) this.f24123p;
            MediaInfo mediaInfo = c0888pArr[i8].f3187m;
            mediaInfo.getClass();
            hashMap.put(mediaInfo.m11605b(), (C4662M) list.get(i8));
        }
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: R */
    public synchronized void mo810R() {
        ((C2385c7) this.f24122o).mo810R();
    }

    /* renamed from: S */
    public String m10084S(int i8, int i9, String str) {
        if (i8 <= 0 || i9 <= 0 || !AbstractC1130L.m2244W("sub", "dub").contains(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C12505z m19796k = ((C12505z) this.f24122o).m19796k(AbstractC5147m.m8448s(AbstractC0203L.m517r(i8, i9, "embed/ani/", "/", "/"), str, "?k=1"));
        AbstractC5444k.m9025e(m19796k);
        return m19796k.f52740i;
    }

    /* renamed from: T */
    public void m10085T(EnumC6222o enumC6222o) {
        RunnableC6200X runnableC6200X = (RunnableC6200X) this.f24123p;
        if (runnableC6200X != null) {
            runnableC6200X.run();
        }
        RunnableC6200X runnableC6200X2 = new RunnableC6200X((C6232y) this.f24121n, enumC6222o);
        this.f24123p = runnableC6200X2;
        ((Handler) this.f24122o).postAtFrontOfQueue(runnableC6200X2);
    }

    /* renamed from: V */
    public void m10086V(Collection collection) {
        AbstractC5444k.m9028h(collection, "incoming");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C9132P2 c9132p2 = (C9132P2) it.next();
            ((C7368u) this.f24121n).put(Integer.valueOf(c9132p2.f38350a), c9132p2);
            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f24122o;
            int i8 = c9132p2.f38350a;
            linkedHashSet.remove(Integer.valueOf(i8));
            linkedHashSet.add(Integer.valueOf(i8));
        }
        m10093c0();
    }

    /* renamed from: W */
    public void m10087W(boolean z8) {
        ((C6057u) this.f24121n).f24108a.setActive(z8);
        ArrayList arrayList = (ArrayList) this.f24123p;
        if (arrayList.size() <= 0) {
            return;
        }
        ((AbstractC12107s) arrayList.get(0)).getClass();
        throw null;
    }

    /* renamed from: X */
    public void m10088X(AbstractC6055s abstractC6055s, Handler handler) {
        C6057u c6057u = (C6057u) this.f24121n;
        if (abstractC6055s == null) {
            c6057u.m10060e(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        c6057u.m10060e(abstractC6055s, handler);
    }

    @Override // p270f2.InterfaceC7099K
    /* renamed from: Y */
    public synchronized void mo811Y(C4719w c4719w, long j8) {
        ((C2385c7) this.f24122o).m4587g(c4719w, j8);
    }

    /* renamed from: Z */
    public void m10089Z(MediaMetadataCompat mediaMetadataCompat) {
        C6057u c6057u = (C6057u) this.f24121n;
        c6057u.f24114g = mediaMetadataCompat;
        if (mediaMetadataCompat.f24039n == null) {
            Parcel obtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat.f24039n = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
            obtain.recycle();
        }
        c6057u.f24108a.setMetadata(mediaMetadataCompat.f24039n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0078, code lost:
    
        if (r7 == r3) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0065  */
    /* JADX WARN: Type inference failed for: r30v0, types: [android.support.v4.media.session.z] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x011a -> B:14:0x0044). Please report as a decompilation issue!!! */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m10090a0(int i8, int i9, String str, AbstractC3097c abstractC3097c) {
        C2295Va c2295Va;
        int i10;
        String m10084S;
        String str2;
        Object m10109x;
        List m10082P;
        String str3;
        List list;
        boolean m9023c;
        ArrayList arrayList;
        JSONObject jSONObject;
        Iterator it;
        SkipTimes skipTimes;
        String str4;
        List list2;
        if (abstractC3097c instanceof C2295Va) {
            c2295Va = (C2295Va) abstractC3097c;
            int i11 = c2295Va.f8316y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2295Va.f8316y = i11 - Integer.MIN_VALUE;
                Object obj = c2295Va.f8314w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c2295Va.f8316y;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    m10084S = m10084S(i8, i9, str);
                    str2 = str;
                    c2295Va.f8307p = str2;
                    c2295Va.f8308q = m10084S;
                    c2295Va.f8316y = 1;
                    m10109x = m10109x(m10084S, c2295Va);
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        m9023c = c2295Va.f8313v;
                        String str5 = c2295Va.f8312u;
                        it = c2295Va.f8311t;
                        List list3 = c2295Va.f8310s;
                        List list4 = c2295Va.f8309r;
                        JSONObject jSONObject2 = (JSONObject) c2295Va.f8308q;
                        str3 = c2295Va.f8307p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            str4 = str5;
                            list2 = list4;
                            arrayList = list3;
                        } catch (IOException unused) {
                            jSONObject = jSONObject2;
                            list = list4;
                            arrayList = list3;
                        }
                        String str6 = str3;
                        if (AbstractC3268E1.m5839a(new C2255Sa(0, m9023c), (String) obj)) {
                            arrayList.add(new StreamItem(str4, "hls", "Auto", m9023c ? "en" : "ja", str6, arrayList.isEmpty(), null, null, null, null, false, 0L, null, null, 16128, null));
                        }
                        jSONObject = jSONObject2;
                        str3 = str6;
                        list = list2;
                        while (it.hasNext()) {
                            String str7 = (String) it.next();
                            try {
                                C2689y3 c2689y3 = (C2689y3) this.f24121n;
                                Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("Referer", str3));
                                c2295Va.f8307p = str3;
                                c2295Va.f8308q = jSONObject;
                                c2295Va.f8309r = list;
                                c2295Va.f8310s = arrayList;
                                c2295Va.f8311t = it;
                                c2295Va.f8312u = str7;
                                c2295Va.f8313v = m9023c;
                                c2295Va.f8316y = 2;
                                Object mo360e = c2689y3.mo360e(str7, m2225d0, c2295Va);
                                if (mo360e != enumC2975a) {
                                    str4 = str7;
                                    list2 = list;
                                    jSONObject2 = jSONObject;
                                    obj = mo360e;
                                    String str62 = str3;
                                    if (AbstractC3268E1.m5839a(new C2255Sa(0, m9023c), (String) obj)) {
                                    }
                                    jSONObject = jSONObject2;
                                    str3 = str62;
                                    list = list2;
                                    while (it.hasNext()) {
                                    }
                                }
                                return enumC2975a;
                            } catch (IOException unused2) {
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            throw new IOException("The requested soundtrack is unavailable");
                        }
                        C0911j m10068b0 = m10068b0(jSONObject, "intro");
                        C0911j m10068b02 = m10068b0(jSONObject, "outro");
                        if (m10068b0 == null && m10068b02 == null) {
                            skipTimes = null;
                        } else {
                            skipTimes = new SkipTimes(m10068b0 != null ? (Double) m10068b0.f3268m : null, m10068b0 != null ? (Double) m10068b0.f3269n : null, m10068b02 != null ? (Double) m10068b02.f3268m : null, m10068b02 != null ? (Double) m10068b02.f3269n : null, (Double) null, (Double) null, (String) null, (String) null, (String) null, 496, (AbstractC5439f) null);
                        }
                        return new SourcesResult(arrayList, list, skipTimes, null, 0L, 16, null);
                    }
                    m10084S = (String) c2295Va.f8308q;
                    String str8 = c2295Va.f8307p;
                    AbstractC4759u.m7881Y(obj);
                    m10109x = obj;
                    str2 = str8;
                }
                JSONObject jSONObject3 = (JSONObject) m10109x;
                m10082P = m10082P(jSONObject3);
                if (!m10082P.isEmpty()) {
                    throw new IOException("No native anime stream");
                }
                List list5 = m10082P;
                List m10108w = m10108w(jSONObject3, m10084S);
                if (AbstractC5444k.m9023c(str2, "sub")) {
                    List list6 = m10108w;
                    if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                        Iterator it2 = list6.iterator();
                        while (it2.hasNext()) {
                            if (!AbstractC7049p.m12340O0(((SubtitleItem) it2.next()).getLabel(), "sign", true)) {
                            }
                        }
                    }
                    throw new IOException("No English dialogue subtitles");
                }
                str3 = m10084S;
                list = m10108w;
                m9023c = AbstractC5444k.m9023c(str2, "dub");
                arrayList = new ArrayList();
                jSONObject = jSONObject3;
                it = list5.iterator();
                while (it.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
            }
        }
        c2295Va = new C2295Va(this, abstractC3097c);
        Object obj2 = c2295Va.f8314w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c2295Va.f8316y;
        if (i10 != 0) {
        }
        JSONObject jSONObject32 = (JSONObject) m10109x;
        m10082P = m10082P(jSONObject32);
        if (!m10082P.isEmpty()) {
        }
    }

    @Override // p118N5.InterfaceC3191k
    public void accept(Object obj, Object obj2) {
        C1951w c1951w = (C1951w) obj;
        C7516d c7516d = (C7516d) obj2;
        switch (this.f24120m) {
            case 5:
                C0872H c0872h = (C0872H) this.f24121n;
                c0872h.m1957g();
                C1934f c1934f = (C1934f) c1951w.m11621e();
                Parcel m9630k0 = c1934f.m9630k0();
                m9630k0.writeString((String) this.f24122o);
                AbstractC6753u.m12046c(m9630k0, (C0881i) this.f24123p);
                c1934f.m9628Q1(m9630k0, 13);
                synchronized (c0872h.f3091q) {
                    try {
                        if (c0872h.f3088n != null) {
                            c0872h.m1959i(2477);
                        }
                        c0872h.f3088n = c7516d;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                AbstractC3556s.m6546g("Not active connection", ((C0872H) this.f24121n).f3083E != 1);
                if (((InterfaceC0878f) this.f24122o) != null) {
                    C1934f c1934f2 = (C1934f) c1951w.m11621e();
                    Parcel m9630k02 = c1934f2.m9630k0();
                    m9630k02.writeString((String) this.f24123p);
                    c1934f2.m9628Q1(m9630k02, 12);
                }
                c7516d.m13036b(null);
                return;
        }
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: b */
    public boolean mo10091b(int i8, C4711s c4711s) {
        AbstractC5444k.m9028h(c4711s, "format");
        if (AbstractC4668T.m7737l(c4711s.f18564n)) {
            String str = null;
            String str2 = c4711s.f18554d;
            if (str2 == null || AbstractC7049p.m12354c1(str2) || str2.equalsIgnoreCase("und")) {
                str2 = null;
            }
            if (str2 != null || ((str2 = c4711s.f18552b) != null && AbstractC3369d0.m6022e(str2))) {
                str = str2;
            }
            ((AtomicReference) this.f24123p).set(str);
        }
        return ((InterfaceC11494c) this.f24122o).mo10091b(i8, c4711s);
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: c */
    public InterfaceC11489Z mo10092c(C4711s c4711s) {
        AbstractC5444k.m9028h(c4711s, "p0");
        return ((InterfaceC11494c) this.f24121n).mo10092c(c4711s);
    }

    /* renamed from: c0 */
    public void m10093c0() {
        Iterator it = ((LinkedHashSet) this.f24122o).iterator();
        AbstractC5444k.m9027g(it, "iterator(...)");
        while (true) {
            C7368u c7368u = (C7368u) this.f24121n;
            if (c7368u.size() <= 2048 || !it.hasNext()) {
                return;
            }
            Object next = it.next();
            AbstractC5444k.m9027g(next, "next(...)");
            int intValue = ((Number) next).intValue();
            if (!((Set) this.f24123p).contains(Integer.valueOf(intValue))) {
                it.remove();
                c7368u.remove(Integer.valueOf(intValue));
            }
        }
    }

    /* renamed from: d */
    public void mo8304d(C5060l c5060l, int i8) {
        c5060l.mo8239D((C4806a) this.f24122o, (C5055g) this.f24123p);
    }

    /* renamed from: d0 */
    public void m10094d0(View view) {
        if (((ArrayList) this.f24123p).remove(view)) {
            C0796y c0796y = (C0796y) this.f24121n;
            AbstractC0762X m10724F = RecyclerView.m10724F(view);
            if (m10724F != null) {
                int i8 = m10724F.f2674o;
                RecyclerView recyclerView = c0796y.f2857a;
                if (recyclerView.m10737I()) {
                    m10724F.f2675p = i8;
                    recyclerView.f25293C0.add(m10724F);
                } else {
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    m10724F.f2660a.setImportantForAccessibility(i8);
                }
                m10724F.f2674o = 0;
            }
        }
    }

    /* renamed from: e */
    public void mo8305e(AbstractC5064p abstractC5064p, int i8) {
        abstractC5064p.mo8239D((C4806a) this.f24122o, (C5055g) this.f24123p);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        AbstractC5444k.m9028h(c0937j, "call");
        C7691l c7691l = (C7691l) this.f24121n;
        if (c7691l.m13314z()) {
            c7691l.mo623k(AbstractC4759u.m7903z(iOException));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r15.equals(r4.f17355d) != false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10095f0(int i8, C4662M c4662m, MediaInfo mediaInfo, String str, long j8) {
        long m9277V;
        long j9;
        C4662M c4662m2;
        String str2;
        SparseArray sparseArray = (SparseArray) this.f24121n;
        C4482l c4482l = (C4482l) sparseArray.get(i8, C4482l.f17351f);
        if (mediaInfo != null) {
            long j10 = mediaInfo.f26652q;
            if (j10 != -1) {
                m9277V = AbstractC5617G.m9277V(j10);
                if (m9277V == -9223372036854775807L) {
                    m9277V = c4482l.f17352a;
                }
                j9 = m9277V;
                boolean z8 = mediaInfo != null ? c4482l.f17354c : mediaInfo.f26649n == 2;
                long j11 = j8 != -9223372036854775807L ? c4482l.f17353b : j8;
                if (j9 != c4482l.f17352a && j11 == c4482l.f17353b && z8 == c4482l.f17354c) {
                    str2 = str;
                    c4662m2 = str2.equals(c4482l.f17356e) ? c4662m : c4662m;
                } else {
                    c4662m2 = c4662m;
                    str2 = str;
                }
                c4482l = new C4482l(j9, j11, z8, c4662m2, str2);
                sparseArray.put(i8, c4482l);
            }
        }
        m9277V = -9223372036854775807L;
        if (m9277V == -9223372036854775807L) {
        }
        j9 = m9277V;
        if (mediaInfo != null) {
        }
        if (j8 != -9223372036854775807L) {
        }
        if (j9 != c4482l.f17352a) {
        }
        c4662m2 = c4662m;
        str2 = str;
        c4482l = new C4482l(j9, j11, z8, c4662m2, str2);
        sparseArray.put(i8, c4482l);
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: g */
    public void mo10096g(int i8) {
        ((InterfaceC11494c) this.f24121n).mo10096g(i8);
    }

    /* renamed from: g0 */
    public void m10097g0(C12505z c12505z) {
        this.f24122o = c12505z;
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: h */
    public void mo10098h(long j8) {
        ((InterfaceC11494c) this.f24121n).mo10098h(j8);
    }

    /* renamed from: h0 */
    public void m10099h0(String str, int i8, String str2) {
        ((HashMap) this.f24121n).put(str, str2);
        ((HashMap) this.f24122o).put(str2, str);
        ((HashMap) this.f24123p).put(str, Integer.valueOf(i8));
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: i */
    public void mo10100i(C11478N c11478n) {
        ((InterfaceC11494c) this.f24121n).mo10100i(c11478n);
    }

    /* renamed from: j */
    public void mo8306j(C5060l c5060l, int i8) {
        c5060l.mo8265a0((C4806a) this.f24122o, (C5055g) this.f24123p);
    }

    /* renamed from: k */
    public void mo8308k(C5072x c5072x, int i8, int i9) {
        String m8279Q = c5072x.m8279Q();
        C5055g c5055g = (C5055g) this.f24123p;
        AbstractC5062n.m8277c((C4806a) this.f24122o, m8279Q, c5055g, i8 | 1);
    }

    @Override // p205X7.InterfaceC5698u
    /* renamed from: l */
    public void mo260l(int i8, AbstractC5065q abstractC5065q) {
        if (abstractC5065q instanceof C5060l) {
            mo8306j((C5060l) abstractC5065q, i8);
        }
    }

    @Override // p205X7.InterfaceC5698u
    /* renamed from: m */
    public void mo261m(int i8, AbstractC5065q abstractC5065q) {
        if (abstractC5065q.getClass() == C5072x.class) {
            mo8308k((C5072x) abstractC5065q, 0, i8);
        } else if (abstractC5065q instanceof C5060l) {
            mo8304d((C5060l) abstractC5065q, i8);
        } else {
            mo8305e((AbstractC5064p) abstractC5065q, i8);
        }
    }

    /* renamed from: n */
    public void m10101n(View view, int i8, boolean z8) {
        RecyclerView recyclerView = ((C0796y) this.f24121n).f2857a;
        int childCount = i8 < 0 ? recyclerView.getChildCount() : m10074H(i8);
        ((C0767b) this.f24122o).m1749W(childCount, z8);
        if (z8) {
            m10078L(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.m10724F(view);
    }

    /* renamed from: o */
    public String m10102o(String str) {
        C12505z c12505z;
        C12505z m19796k;
        if (AbstractC7049p.m12354c1(str)) {
            str = null;
        }
        if (str != null && (m19796k = (c12505z = (C12505z) this.f24122o).m19796k(str)) != null) {
            if (!m19796k.f52741j || !AbstractC5444k.m9023c(m19796k.f52735d, c12505z.f52735d) || m19796k.f52736e != c12505z.f52736e || m19796k.f52733b.length() != 0 || m19796k.f52734c.length() != 0) {
                m19796k = null;
            }
            if (m19796k != null) {
                return m19796k.f52740i;
            }
        }
        return null;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        InterfaceC3590l mo2384l;
        C7691l c7691l = (C7691l) this.f24121n;
        AbstractC5444k.m9028h(c0937j, "call");
        try {
            Context context = (Context) this.f24122o;
            String str = (String) this.f24123p;
            int i8 = c12476j.f52603p;
            if (i8 == 429) {
                try {
                    context.getSharedPreferences("frog_manga_community_schedule", 0).edit().putLong("retry:" + str, AbstractC5275J0.m8805e(System.currentTimeMillis(), C12476J.m19737c("Retry-After", c12476j))).apply();
                } finally {
                }
            }
            if (!c12476j.m19739e()) {
                throw new IllegalStateException((str + " returned HTTP " + i8).toString());
            }
            AbstractC12477K abstractC12477K = c12476j.f52606s;
            if (abstractC12477K == null || (mo2384l = abstractC12477K.mo2384l()) == null) {
                throw new IllegalStateException("Empty community response");
            }
            if (mo2384l.mo6574j(1500001L)) {
                throw new IllegalStateException("Community response exceeded the size limit");
            }
            C11869z m19053j = AbstractC11858o.m19053j(C5253C.f21162b.m19040d(mo2384l.mo6583v()));
            c12476j.close();
            if (c7691l.m13314z()) {
                c7691l.mo623k(m19053j);
            }
        } catch (Exception e3) {
            if (c7691l.m13314z()) {
                c7691l.mo623k(AbstractC4759u.m7903z(e3));
            }
        }
    }

    /* renamed from: q */
    public void m10103q(View view, int i8, ViewGroup.LayoutParams layoutParams, boolean z8) {
        RecyclerView recyclerView = ((C0796y) this.f24121n).f2857a;
        int childCount = i8 < 0 ? recyclerView.getChildCount() : m10074H(i8);
        ((C0767b) this.f24122o).m1749W(childCount, z8);
        if (z8) {
            m10078L(view);
        }
        AbstractC0762X m10724F = RecyclerView.m10724F(view);
        if (m10724F != null) {
            if (!m10724F.m1716i() && !m10724F.m1721n()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + m10724F + recyclerView.m10773w());
            }
            m10724F.f2668i &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m10104r(int i8, int i9, String str, AbstractC3097c abstractC3097c) {
        C2269Ta c2269Ta;
        int i10;
        String m10084S;
        JSONObject jSONObject;
        if (abstractC3097c instanceof C2269Ta) {
            c2269Ta = (C2269Ta) abstractC3097c;
            int i11 = c2269Ta.f8228t;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2269Ta.f8228t = i11 - Integer.MIN_VALUE;
                Object obj = c2269Ta.f8226r;
                Object obj2 = EnumC2975a.f10724m;
                i10 = c2269Ta.f8228t;
                boolean z8 = true;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    m10084S = m10084S(i8, i9, str);
                    c2269Ta.f8224p = str;
                    c2269Ta.f8225q = m10084S;
                    c2269Ta.f8228t = 1;
                    obj = m10109x(m10084S, c2269Ta);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m10084S = c2269Ta.f8225q;
                    str = c2269Ta.f8224p;
                    AbstractC4759u.m7881Y(obj);
                }
                jSONObject = (JSONObject) obj;
                if (!m10082P(jSONObject).isEmpty()) {
                    if (!AbstractC5444k.m9023c(str, "dub")) {
                        List m10108w = m10108w(jSONObject, m10084S);
                        if (!(m10108w instanceof Collection) || !m10108w.isEmpty()) {
                            Iterator it = m10108w.iterator();
                            while (it.hasNext()) {
                                if (!AbstractC7049p.m12340O0(((SubtitleItem) it.next()).getLabel(), "sign", true)) {
                                    break;
                                }
                            }
                        }
                    }
                    return Boolean.valueOf(z8);
                }
                z8 = false;
                return Boolean.valueOf(z8);
            }
        }
        c2269Ta = new C2269Ta(this, abstractC3097c);
        Object obj3 = c2269Ta.f8226r;
        Object obj22 = EnumC2975a.f10724m;
        i10 = c2269Ta.f8228t;
        boolean z82 = true;
        if (i10 != 0) {
        }
        jSONObject = (JSONObject) obj3;
        if (!m10082P(jSONObject).isEmpty()) {
        }
        z82 = false;
        return Boolean.valueOf(z82);
    }

    /* renamed from: s */
    public void m10105s(ArrayList arrayList) {
        this.f24123p = arrayList;
    }

    /* renamed from: t */
    public C0179c m10106t() {
        InterfaceC12497r interfaceC12497r;
        C12470D c12470d = (C12470D) this.f24121n;
        if (c12470d == null) {
            throw new NullPointerException("client not set");
        }
        C12469C m19709a = c12470d.m19709a();
        C12468B c12468b = C0179c.f637d;
        ArrayList arrayList = (ArrayList) this.f24123p;
        if (arrayList != null) {
            C12505z c12505z = (C12505z) this.f24122o;
            AbstractC5444k.m9025e(c12505z);
            interfaceC12497r = new C0177a(c12505z.f52735d, arrayList);
        } else {
            interfaceC12497r = InterfaceC12497r.f52713a;
        }
        m19709a.m19707c(interfaceC12497r);
        C12470D c12470d2 = new C12470D(m19709a);
        C12505z c12505z2 = (C12505z) this.f24122o;
        if (c12505z2 != null) {
            return new C0179c(c12470d2, c12505z2);
        }
        throw new IllegalStateException("url not set");
    }

    public String toString() {
        switch (this.f24120m) {
            case 3:
                return ((C0767b) this.f24122o).toString() + ", hidden list:" + ((ArrayList) this.f24123p).size();
            case 22:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f24121n);
                sb.append('{');
                C11272S c11272s = (C11272S) ((C11272S) this.f24122o).f47927o;
                String str = "";
                while (c11272s != null) {
                    Object obj = c11272s.f47926n;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    c11272s = (C11272S) c11272s.f47927o;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: u */
    public synchronized void mo817u() {
        ((C2385c7) this.f24122o).mo817u();
        C7147q0 c7147q0 = (C7147q0) this.f24123p;
        InterfaceC7100L interfaceC7100L = (InterfaceC7100L) this.f24121n;
        Objects.requireNonNull(interfaceC7100L);
        c7147q0.m12480f(new C7126g(interfaceC7100L, 0), true);
    }

    /* renamed from: v */
    public String m10107v(String str, long j8, int i8, long j9) {
        StringBuilder sb = new StringBuilder();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f24121n;
            int size = arrayList.size();
            ArrayList arrayList2 = (ArrayList) this.f24123p;
            if (i9 >= size) {
                sb.append((String) arrayList2.get(arrayList.size()));
                return sb.toString();
            }
            sb.append((String) arrayList2.get(i9));
            if (((Integer) arrayList.get(i9)).intValue() == 1) {
                sb.append(str);
            } else {
                int intValue = ((Integer) arrayList.get(i9)).intValue();
                ArrayList arrayList3 = (ArrayList) this.f24122o;
                if (intValue == 2) {
                    sb.append(String.format(Locale.US, (String) arrayList3.get(i9), Long.valueOf(j8)));
                } else if (((Integer) arrayList.get(i9)).intValue() == 3) {
                    sb.append(String.format(Locale.US, (String) arrayList3.get(i9), Integer.valueOf(i8)));
                } else if (((Integer) arrayList.get(i9)).intValue() == 4) {
                    sb.append(String.format(Locale.US, (String) arrayList3.get(i9), Long.valueOf(j9)));
                }
            }
            i9++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0020 A[SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List m10108w(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray("tracks");
        if (optJSONArray == null) {
            return C1157z.f3959m;
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(it.mo2221a());
            SubtitleItem subtitleItem = null;
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("label");
                if (AbstractC1130L.m2244W("captions", "subtitles").contains(optJSONObject.optString("kind"))) {
                    AbstractC5444k.m9025e(optString);
                    if (AbstractC7056w.m12391I0(optString, "English", true)) {
                        String optString2 = optJSONObject.optString("file");
                        AbstractC5444k.m9027g(optString2, "optString(...)");
                        String m10102o = m10102o(optString2);
                        if (m10102o != null) {
                            subtitleItem = new SubtitleItem(m10102o, optString, "en", (String) null, str, (Map) null, 40, (AbstractC5439f) null);
                        }
                        if (subtitleItem == null) {
                            arrayList.add(subtitleItem);
                        }
                    }
                }
            }
            if (subtitleItem == null) {
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (hashSet.add(((SubtitleItem) obj).getUrl())) {
                arrayList2.add(obj);
            }
        }
        return AbstractC1147p.m2324j1(arrayList2, AbstractC12295c.m19534k(new C2171M9(8), new C2171M9(9)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0049, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m10109x(String str, AbstractC3097c abstractC3097c) {
        C2282Ua c2282Ua;
        int i8;
        C7045l m12323b;
        String str2;
        String m10102o;
        if (abstractC3097c instanceof C2282Ua) {
            c2282Ua = (C2282Ua) abstractC3097c;
            int i9 = c2282Ua.f8261s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2282Ua.f8261s = i9 - Integer.MIN_VALUE;
                Object obj = c2282Ua.f8259q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2282Ua.f8261s;
                C2689y3 c2689y3 = (C2689y3) this.f24121n;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C1119A c1119a = C1119A.f3913m;
                    c2282Ua.f8258p = str;
                    c2282Ua.f8261s = 1;
                    obj = c2689y3.mo360e(str, c1119a, c2282Ua);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return new JSONObject((String) obj);
                    }
                    str = c2282Ua.f8258p;
                    AbstractC4759u.m7881Y(obj);
                }
                m12323b = ((C7047n) this.f24123p).m12323b((String) obj, 0);
                if (m12323b != null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null || (m10102o = m10102o(str2)) == null) {
                    throw new IOException("Episode unavailable");
                }
                Map m16471y = AbstractC10303E.m16471y("Referer", str);
                c2282Ua.f8258p = null;
                c2282Ua.f8261s = 2;
                obj = c2689y3.mo360e(m10102o, m16471y, c2282Ua);
            }
        }
        c2282Ua = new C2282Ua(this, abstractC3097c);
        Object obj2 = c2282Ua.f8259q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2282Ua.f8261s;
        C2689y3 c2689y32 = (C2689y3) this.f24121n;
        if (i8 != 0) {
        }
        m12323b = ((C7047n) this.f24123p).m12323b((String) obj2, 0);
        if (m12323b != null) {
        }
        throw new IOException("Episode unavailable");
    }

    /* renamed from: y */
    public void m10110y(C12470D c12470d) {
        this.f24121n = c12470d;
    }

    /* renamed from: z */
    public void m10111z(int i8) {
        AbstractC0762X m10724F;
        int m10074H = m10074H(i8);
        ((C0767b) this.f24122o).m1750X(m10074H);
        RecyclerView recyclerView = ((C0796y) this.f24121n).f2857a;
        View childAt = recyclerView.getChildAt(m10074H);
        if (childAt != null && (m10724F = RecyclerView.m10724F(childAt)) != null) {
            if (m10724F.m1716i() && !m10724F.m1721n()) {
                throw new IllegalArgumentException("called detach on an already detached child " + m10724F + recyclerView.m10773w());
            }
            m10724F.m1708a(256);
        }
        recyclerView.detachViewFromParent(m10074H);
    }

    public C6062z(C2385c7 c2385c7, C3189i c3189i, C2961c[] c2961cArr, int i8) {
        this.f24120m = 10;
        this.f24123p = c2385c7;
        this.f24121n = c3189i;
        this.f24122o = c2961cArr;
    }

    public /* synthetic */ C6062z(Object obj, Object obj2, Object obj3, int i8) {
        this.f24120m = i8;
        this.f24121n = obj;
        this.f24122o = obj2;
        this.f24123p = obj3;
    }

    public C6062z(int i8) {
        this.f24120m = i8;
        switch (i8) {
            case 11:
                C3288J1 c3288j1 = C3288J1.f11837u;
                C3292K1 c3292k1 = C3292K1.f11842u;
                this.f24121n = c3288j1;
                this.f24122o = c3292k1;
                this.f24123p = new ConcurrentHashMap();
                break;
            case 28:
                this.f24121n = new C7368u();
                this.f24122o = new LinkedHashSet();
                this.f24123p = C1120B.f3914m;
                break;
            default:
                this.f24121n = new HashMap();
                this.f24122o = new HashMap();
                this.f24123p = new HashMap();
                break;
        }
    }

    public C6062z(C1305h c1305h) {
        this.f24120m = 8;
        this.f24123p = c1305h;
        this.f24122o = new AtomicLong((AbstractC1929a.f6966b.nextLong() & 65535) * 10000);
    }

    public C6062z(CastDevice castDevice, C1092H c1092h) {
        this.f24120m = 4;
        AbstractC3556s.m6545f(castDevice, "CastDevice parameter cannot be null");
        this.f24121n = castDevice;
        this.f24122o = c1092h;
    }

    public C6062z(C2689y3 c2689y3) {
        this.f24120m = 9;
        this.f24121n = c2689y3;
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://cdn.4animo.xyz/");
        this.f24122o = c12504y.m19777d();
        this.f24123p = new C7047n("\\bsourcesUrl\\s*=\\s*['\"]([^'\"]+)['\"]");
    }

    public C6062z(AbstractServiceC6233z abstractServiceC6233z) {
        this.f24120m = 19;
        this.f24121n = new C6232y(abstractServiceC6233z);
        this.f24122o = new Handler();
    }

    public C6062z(C0796y c0796y) {
        this.f24120m = 3;
        this.f24121n = c0796y;
        this.f24122o = new C0767b(0);
        this.f24123p = new ArrayList();
    }

    public C6062z(C3343X1 c3343x1) {
        this.f24120m = 13;
        this.f24122o = c3343x1;
        this.f24121n = new SparseArray();
        this.f24123p = new HashMap();
    }

    public C6062z(InterfaceC4717v interfaceC4717v, InterfaceC7100L interfaceC7100L, InterfaceC7100L interfaceC7100L2, C7147q0 c7147q0) {
        this.f24120m = 20;
        AbstractC3489c.m6488y("Creating a self loop in the chain: " + interfaceC7100L, interfaceC7100L != interfaceC7100L2);
        this.f24121n = interfaceC7100L;
        this.f24122o = new C2385c7(interfaceC4717v, interfaceC7100L2, c7147q0);
        this.f24123p = c7147q0;
    }

    public C6062z(InterfaceC1746r interfaceC1746r) {
        this.f24120m = 1;
        this.f24121n = interfaceC1746r;
    }

    public C6062z(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.f24120m = 27;
        this.f24123p = arrayList;
        this.f24121n = arrayList2;
        this.f24122o = arrayList3;
    }

    public C6062z(Context context, LocationManager locationManager) {
        this.f24120m = 26;
        this.f24123p = new C8853A();
        this.f24121n = context;
        this.f24122o = locationManager;
    }

    public C6062z(String str) {
        this.f24120m = 22;
        C11272S c11272s = new C11272S(28, false);
        this.f24122o = c11272s;
        this.f24123p = c11272s;
        this.f24121n = str;
    }

    public C6062z(InterfaceC4885h[] interfaceC4885hArr) {
        this.f24120m = 23;
        C7748D c7748d = new C7748D();
        C4890m c4890m = new C4890m(false);
        InterfaceC4885h[] interfaceC4885hArr2 = new InterfaceC4885h[interfaceC4885hArr.length + 2];
        this.f24121n = interfaceC4885hArr2;
        System.arraycopy(interfaceC4885hArr, 0, interfaceC4885hArr2, 0, interfaceC4885hArr.length);
        this.f24122o = c7748d;
        this.f24123p = c4890m;
        interfaceC4885hArr2[interfaceC4885hArr.length] = c7748d;
        interfaceC4885hArr2[interfaceC4885hArr.length + 1] = c4890m;
    }

    public C6062z(InterfaceC4851F interfaceC4851F, C6062z c6062z) {
        this.f24120m = 17;
        this.f24121n = interfaceC4851F;
        this.f24122o = c6062z;
        this.f24123p = interfaceC4851F.getValue();
    }

    public C6062z(InterfaceC11494c interfaceC11494c, AtomicReference atomicReference) {
        this.f24120m = 29;
        this.f24122o = interfaceC11494c;
        this.f24123p = atomicReference;
        this.f24121n = interfaceC11494c;
    }

    public C6062z(Context context) {
        this.f24120m = 21;
        this.f24121n = context;
        this.f24122o = new C7115a0();
    }

    public C6062z(Context context, ComponentName componentName, PendingIntent pendingIntent) {
        this.f24120m = 0;
        this.f24123p = new ArrayList();
        if (context != null) {
            if (!TextUtils.isEmpty("CastMediaSession")) {
                if (componentName == null) {
                    int i8 = AbstractC4039a.f14814a;
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setPackage(context.getPackageName());
                    List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers.size() == 1) {
                        ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                        componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                    } else {
                        if (queryBroadcastReceivers.size() > 1) {
                            Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                        }
                        componentName = null;
                    }
                    if (componentName == null) {
                        Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                    }
                }
                if (componentName != null && pendingIntent == null) {
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent2.setComponent(componentName);
                    pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
                }
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 29) {
                    this.f24121n = new C6059w(context);
                } else if (i9 >= 28) {
                    this.f24121n = new C6058v(context);
                } else {
                    this.f24121n = new C6057u(context);
                }
                m10088X(new C6052p(0), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
                ((C6057u) this.f24121n).f24108a.setMediaButtonReceiver(pendingIntent);
                this.f24122o = new C2770w(context, ((C6057u) this.f24121n).f24110c);
                if (f24118q == 0) {
                    f24118q = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        throw new IllegalArgumentException("context must not be null");
    }

    public C6062z(ArrayList arrayList, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        this.f24120m = 18;
        AbstractC5444k.m9028h(interfaceC5042c, "onToggle");
        AbstractC5444k.m9028h(interfaceC5040a, "onNew");
        this.f24123p = arrayList;
        this.f24121n = interfaceC5042c;
        this.f24122o = interfaceC5040a;
    }

    public C6062z(AudioTrack audioTrack, C7103O c7103o) {
        this.f24120m = 24;
        this.f24121n = audioTrack;
        this.f24122o = c7103o;
        this.f24123p = new AudioRouting.OnRoutingChangedListener() { // from class: i2.x
            /* JADX WARN: Code restructure failed: missing block: B:3:0x0009, code lost:
            
                r3 = r3.getRoutedDevice();
             */
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onRoutingChanged(AudioRouting audioRouting) {
                AudioDeviceInfo routedDevice;
                C6062z c6062z = C6062z.this;
                if (((C7774x) c6062z.f24123p) == null || routedDevice == null) {
                    return;
                }
                ((C7103O) c6062z.f24122o).m12441c(routedDevice);
            }
        };
        audioTrack.addOnRoutingChangedListener((C7774x) this.f24123p, new Handler(Looper.myLooper()));
    }

    public C6062z(C7776z c7776z) {
        this.f24120m = 25;
        this.f24123p = c7776z;
        this.f24121n = new Handler(Looper.myLooper());
        this.f24122o = new C7775y(this);
    }
}
