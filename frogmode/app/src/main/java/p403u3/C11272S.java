package p403u3;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.AbstractC6055s;
import android.support.v4.media.session.C6054r;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.EditText;
import com.anilili.playback.PlaybackService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.BinderC6737q;
import com.google.android.gms.internal.cast.C6598H0;
import com.google.android.gms.internal.cast.C6733p;
import com.google.android.gms.internal.cast.C6749t;
import com.google.android.gms.internal.cast.EnumC6706i0;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.text.BreakIterator;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import org.chromium.net.UrlRequest;
import org.json.JSONArray;
import org.json.JSONObject;
import p003A2.C0061c;
import p003A2.C0086o0;
import p003A2.RunnableC0045N;
import p026D.C0478A;
import p038E3.AbstractC0762X;
import p038E3.C0743D;
import p038E3.C0770c0;
import p038E3.C0778g0;
import p040E5.C0872H;
import p041E6.C0913l;
import p045F1.C1050a;
import p045F1.C1058i;
import p049F5.C1095c;
import p050F6.C1157z;
import p055G2.InterfaceC1211S;
import p055G2.RunnableC1210Q;
import p058G5.AbstractC1304g;
import p058G5.C1305h;
import p064H2.C1426f;
import p067H5.C1480g;
import p067H5.InterfaceC1474a;
import p072I2.C1742n;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p083J5.C1930b;
import p083J5.C1934f;
import p083J5.C1940l;
import p083J5.C1951w;
import p083J5.InterfaceC1941m;
import p085J7.AbstractC1965l;
import p095L.C2770w;
import p101L5.C2967i;
import p109M4.C3057n0;
import p110M5.C3085d;
import p118N5.InterfaceC3191k;
import p125O4.C3260C1;
import p125O4.C3359b0;
import p125O4.C3411l2;
import p129P.AbstractC3487a;
import p134P5.AbstractC3556s;
import p155S0.InterfaceC4038e;
import p156S1.AbstractC4039a;
import p164T1.C4481k;
import p165T2.C4484a;
import p172U1.AbstractC4686f0;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4719w;
import p172U1.InterfaceC4684e0;
import p172U1.InterfaceC4717v;
import p174U3.AbstractC4759u;
import p178U7.AbstractC4814i;
import p178U7.C4807b;
import p178U7.C4808c;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5632o;
import p225a2.C5890n;
import p225a2.C5891o;
import p225a2.InterfaceC5883g;
import p241b7.C6433e;
import p241b7.C6434f;
import p246c3.C6473c;
import p279g2.C7402D;
import p279g2.C7436g;
import p283g6.C7516d;
import p283g6.InterfaceC7513a;
import p288h2.C7541b;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.DesugarCollections;
import p339m6.C10161A;
import p339m6.C10162B;
import p339m6.C10173M;
import p339m6.InterfaceFutureC10167G;
import p349o.AbstractC10303E;
import p384s.AbstractC10834n;
import p384s.C10817H;
import p384s.C10833m;
import p395t2.AbstractC10980c;
import p396t3.AbstractServiceC11034O0;
import p396t3.C11102p0;
import p396t3.C11108r0;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.C11120v0;
import p396t3.C11124w1;
import p396t3.InterfaceC11105q0;
import p436y3.C12068C;
import p436y3.C12073H;
import p436y3.C12082Q;
import p436y3.C12095g;
import p436y3.C12108t;
import p436y3.C12112x;
import p442z0.AbstractC12295c;

/* renamed from: u3.S */
/* loaded from: classes3.dex */
public class C11272S implements InterfaceC3191k, InterfaceC1474a, InterfaceC1941m, InterfaceC11105q0, InterfaceC4038e, InterfaceC5883g, InterfaceC7513a, InterfaceC4717v {

    /* renamed from: m */
    public final /* synthetic */ int f47925m;

    /* renamed from: n */
    public Object f47926n;

    /* renamed from: o */
    public Object f47927o;

    public /* synthetic */ C11272S(int i8, boolean z8) {
        this.f47925m = i8;
    }

    /* renamed from: F */
    public static void m18495F(Bundle bundle) {
        if (bundle != null) {
            ClassLoader classLoader = C11272S.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
        }
    }

    /* renamed from: A */
    public Object m18496A() {
        C4808c c4808c = (C4808c) this.f47926n;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) c4808c.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            c4808c.set(new SoftReference(arrayDeque));
        }
        return !arrayDeque.isEmpty() ? arrayDeque.pop() : ((Supplier) this.f47927o).get();
    }

    /* renamed from: B */
    public void m18497B() {
        switch (this.f47925m) {
            case 2:
                int[] iArr = (int[]) this.f47926n;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                this.f47927o = null;
                break;
            default:
                this.f47926n = null;
                this.f47927o = null;
                break;
        }
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public C5890n mo254d() {
        return new C5890n((Context) this.f47926n, ((InterfaceC5883g) this.f47927o).mo254d());
    }

    /* renamed from: D */
    public void m18499D(C7436g c7436g) {
        synchronized (c7436g) {
        }
        Handler handler = (Handler) this.f47926n;
        if (handler != null) {
            handler.post(new RunnableC1210Q(this, c7436g, 1));
        }
    }

    /* renamed from: E */
    public byte[] m18500E(C4484a c4484a) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f47926n;
        byteArrayOutputStream.reset();
        DataOutputStream dataOutputStream = (DataOutputStream) this.f47927o;
        try {
            dataOutputStream.writeBytes(c4484a.f17366a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(c4484a.f17367b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(c4484a.f17368c);
            dataOutputStream.writeLong(c4484a.f17369d);
            dataOutputStream.write(c4484a.f17370e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: G */
    public C10162B mo16763G(C11120v0 c11120v0, C11114t0 c11114t0, AbstractC4686f0 abstractC4686f0) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    /* renamed from: H */
    public void m18501H(int i8) {
        int[] iArr = (int[]) this.f47926n;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i8, 10) + 1];
            this.f47926n = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i8 >= iArr.length) {
            int length = iArr.length;
            while (length <= i8) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f47926n = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f47926n;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    /* renamed from: I */
    public InterfaceC1743o m18502I(Object... objArr) {
        Constructor m190j;
        synchronized (((AtomicBoolean) this.f47927o)) {
            if (!((AtomicBoolean) this.f47927o).get()) {
                try {
                    m190j = ((C0061c) this.f47926n).m190j();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f47927o).set(true);
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating extension", e3);
                }
            }
            m190j = null;
        }
        if (m190j == null) {
            return null;
        }
        try {
            return (InterfaceC1743o) m190j.newInstance(objArr);
        } catch (Exception e8) {
            throw new IllegalStateException("Unexpected error creating extractor", e8);
        }
    }

    /* renamed from: J */
    public boolean m18503J() {
        return (((StringBuilder) this.f47927o) == null && ((String) this.f47926n) == null) ? false : true;
    }

    /* renamed from: K */
    public void m18504K(int i8, int i9) {
        int[] iArr = (int[]) this.f47926n;
        if (iArr == null || i8 >= iArr.length) {
            return;
        }
        int i10 = i8 + i9;
        m18501H(i10);
        int[] iArr2 = (int[]) this.f47926n;
        System.arraycopy(iArr2, i8, iArr2, i10, (iArr2.length - i8) - i9);
        Arrays.fill((int[]) this.f47926n, i8, i10, -1);
        ArrayList arrayList = (ArrayList) this.f47927o;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0770c0 c0770c0 = (C0770c0) ((ArrayList) this.f47927o).get(size);
            int i11 = c0770c0.f2699m;
            if (i11 >= i8) {
                c0770c0.f2699m = i11 + i9;
            }
        }
    }

    /* renamed from: L */
    public void m18505L(int i8, int i9) {
        int[] iArr = (int[]) this.f47926n;
        if (iArr == null || i8 >= iArr.length) {
            return;
        }
        int i10 = i8 + i9;
        m18501H(i10);
        int[] iArr2 = (int[]) this.f47926n;
        System.arraycopy(iArr2, i10, iArr2, i8, (iArr2.length - i8) - i9);
        int[] iArr3 = (int[]) this.f47926n;
        Arrays.fill(iArr3, iArr3.length - i9, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f47927o;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0770c0 c0770c0 = (C0770c0) ((ArrayList) this.f47927o).get(size);
            int i11 = c0770c0.f2699m;
            if (i11 >= i8) {
                if (i11 < i10) {
                    ((ArrayList) this.f47927o).remove(size);
                } else {
                    c0770c0.f2699m = i11 - i9;
                }
            }
        }
    }

    /* renamed from: M */
    public C0743D m18506M(AbstractC0762X abstractC0762X, int i8) {
        C0778g0 c0778g0;
        C0743D c0743d;
        C10817H c10817h = (C10817H) this.f47926n;
        int m17370d = c10817h.m17370d(abstractC0762X);
        if (m17370d >= 0 && (c0778g0 = (C0778g0) c10817h.m17375i(m17370d)) != null) {
            int i9 = c0778g0.f2747a;
            if ((i9 & i8) != 0) {
                int i10 = i9 & (~i8);
                c0778g0.f2747a = i10;
                if (i8 == 4) {
                    c0743d = c0778g0.f2748b;
                } else {
                    if (i8 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0743d = c0778g0.f2749c;
                }
                if ((i10 & 12) == 0) {
                    c10817h.m17373g(m17370d);
                    c0778g0.f2747a = 0;
                    c0778g0.f2748b = null;
                    c0778g0.f2749c = null;
                    C0778g0.f2746d.m1230K(c0778g0);
                }
                return c0743d;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* renamed from: N */
    public List m18507N(InterfaceC5042c interfaceC5042c, String str) {
        ?? m7903z;
        Object m7903z2;
        if (AbstractC5444k.m9023c(str, (String) this.f47926n)) {
            return (List) this.f47927o;
        }
        try {
            JSONArray jSONArray = new JSONArray(str == null ? "[]" : str);
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
            m7903z = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                Object obj = null;
                if (optJSONObject != null) {
                    try {
                        m7903z2 = interfaceC5042c.mo350c(optJSONObject);
                    } catch (Throwable th) {
                        m7903z2 = AbstractC4759u.m7903z(th);
                    }
                    if (!(m7903z2 instanceof C0913l)) {
                        obj = m7903z2;
                    }
                }
                if (obj != null) {
                    m7903z.add(obj);
                }
            }
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        C1157z c1157z = C1157z.f3959m;
        boolean z8 = m7903z instanceof C0913l;
        C1157z c1157z2 = m7903z;
        if (z8) {
            c1157z2 = c1157z;
        }
        C1157z c1157z3 = c1157z2;
        this.f47926n = str;
        this.f47927o = c1157z3;
        return c1157z3;
    }

    /* renamed from: O */
    public void m18508O(Object obj) {
        C4808c c4808c = (C4808c) this.f47926n;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) c4808c.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            c4808c.set(new SoftReference(arrayDeque));
        }
        if (arrayDeque.size() < 12) {
            arrayDeque.push(obj);
        }
    }

    /* renamed from: P */
    public void m18509P(AbstractC0762X abstractC0762X) {
        C0778g0 c0778g0 = (C0778g0) ((C10817H) this.f47926n).get(abstractC0762X);
        if (c0778g0 == null) {
            return;
        }
        c0778g0.f2747a &= -2;
    }

    /* renamed from: Q */
    public void m18510Q(AbstractC0762X abstractC0762X) {
        C10833m c10833m = (C10833m) this.f47927o;
        int m17398i = c10833m.m17398i() - 1;
        while (true) {
            if (m17398i < 0) {
                break;
            }
            if (abstractC0762X == c10833m.m17399j(m17398i)) {
                Object[] objArr = c10833m.f46058o;
                Object obj = objArr[m17398i];
                Object obj2 = AbstractC10834n.f46060a;
                if (obj != obj2) {
                    objArr[m17398i] = obj2;
                    c10833m.f46056m = true;
                }
            } else {
                m17398i--;
            }
        }
        C0778g0 c0778g0 = (C0778g0) ((C10817H) this.f47926n).remove(abstractC0762X);
        if (c0778g0 != null) {
            c0778g0.f2747a = 0;
            c0778g0.f2748b = null;
            c0778g0.f2749c = null;
            C0778g0.f2746d.m1230K(c0778g0);
        }
    }

    /* renamed from: R */
    public void m18511R() {
        StringBuilder sb = (StringBuilder) this.f47927o;
        if (sb != null) {
            String[] strArr = AbstractC4814i.f19073a;
            if (sb.length() <= 8192) {
                sb.delete(0, sb.length());
                AbstractC4814i.f19077e.m18508O(sb);
            }
            this.f47927o = null;
        }
        this.f47926n = null;
    }

    /* renamed from: S */
    public void m18512S(AbstractC6055s abstractC6055s, Handler handler) {
        C11266L c11266l = (C11266L) this.f47926n;
        synchronized (c11266l.f47907d) {
            c11266l.f47915l = abstractC6055s;
            c11266l.f47904a.setCallback((C6054r) abstractC6055s.f24104e, handler);
            abstractC6055s.m10039Q(c11266l, handler);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.AbstractCollection, java.util.List] */
    /* renamed from: T */
    public void m18513T(C11281a0 c11281a0) {
        C11266L c11266l = (C11266L) this.f47926n;
        c11266l.f47910g = c11281a0;
        synchronized (c11266l.f47907d) {
            for (int beginBroadcast = c11266l.f47909f.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                try {
                    ((InterfaceC11287f) c11266l.f47909f.getBroadcastItem(beginBroadcast)).mo18473L0(c11281a0);
                } catch (RemoteException | SecurityException e3) {
                    Log.e("MediaSessionCompat", "Dead object in setPlaybackState.", e3);
                }
            }
            c11266l.f47909f.finishBroadcast();
        }
        MediaSession mediaSession = c11266l.f47904a;
        if (c11281a0.f47962x == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(c11281a0.f47951m, c11281a0.f47952n, c11281a0.f47954p, c11281a0.f47958t);
            builder.setBufferedPosition(c11281a0.f47953o);
            builder.setActions(c11281a0.f47955q);
            builder.setErrorMessage(c11281a0.f47957s);
            for (C11279Z c11279z : c11281a0.f47959u) {
                PlaybackState.CustomAction customAction = c11279z.f47948q;
                if (customAction == null) {
                    PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(c11279z.f47944m, c11279z.f47945n, c11279z.f47946o);
                    builder2.setExtras(c11279z.f47947p);
                    customAction = builder2.build();
                }
                if (customAction != null) {
                    builder.addCustomAction(customAction);
                }
            }
            builder.setActiveQueueItemId(c11281a0.f47960v);
            builder.setExtras(c11281a0.f47961w);
            c11281a0.f47962x = builder.build();
        }
        mediaSession.setPlaybackState(c11281a0.f47962x);
    }

    /* renamed from: U */
    public InterfaceC1724I m18514U(int i8) {
        int i9 = 0;
        while (true) {
            int[] iArr = (int[]) this.f47926n;
            if (i9 >= iArr.length) {
                AbstractC5622e.m9357d("BaseMediaChunkOutput", "Unmatched track of type: " + i8);
                return new C1742n();
            }
            if (i8 == iArr[i9]) {
                return ((C0086o0[]) this.f47927o)[i9];
            }
            i9++;
        }
    }

    /* renamed from: V */
    public String m18515V() {
        StringBuilder sb = (StringBuilder) this.f47927o;
        if (sb == null) {
            String str = (String) this.f47926n;
            return str != null ? str : "";
        }
        this.f47926n = sb.toString();
        AbstractC4814i.m7980m((StringBuilder) this.f47927o);
        this.f47927o = null;
        return (String) this.f47926n;
    }

    /* renamed from: W */
    public void m18516W(C4657H0 c4657h0) {
        Handler handler = (Handler) this.f47926n;
        if (handler != null) {
            handler.post(new RunnableC0045N(this, 5, c4657h0));
        }
    }

    /* renamed from: X */
    public void m18517X(boolean z8, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.f47926n)) {
            hashMap = new HashMap((Map) this.f47926n);
        }
        synchronized (((Map) this.f47927o)) {
            hashMap2 = new HashMap((Map) this.f47927o);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z8 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m11611U(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z8 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C7516d) entry2.getKey()).m13037c(new C3085d(status));
            }
        }
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: a */
    public EGLSurface mo5045a(EGLDisplay eGLDisplay, Object obj, int i8, boolean z8) {
        int[] iArr;
        int[] iArr2 = AbstractC5619b.f22465f;
        if (i8 == 3 || i8 == 10) {
            iArr = AbstractC5619b.f22461b;
        } else {
            if (i8 != 7 && i8 != 6) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unsupported color transfer: "));
            }
            iArr = AbstractC5619b.f22462c;
            if (!z8) {
                if (i8 == 6) {
                    if (!AbstractC5619b.m9351x()) {
                        throw new C5632o("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = AbstractC5619b.f22463d;
                } else {
                    if (!AbstractC5619b.m9353z("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new C5632o("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = AbstractC5619b.f22464e;
                }
            }
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, AbstractC5619b.m9348u(eGLDisplay, iArr), obj, iArr2, 0);
        AbstractC5619b.m9330c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override // p118N5.InterfaceC3191k
    public void accept(Object obj, Object obj2) {
        C0872H c0872h = (C0872H) this.f47926n;
        String str = (String) this.f47927o;
        C7516d c7516d = (C7516d) obj2;
        c0872h.m1957g();
        C1934f c1934f = (C1934f) ((C1951w) obj).m11621e();
        Parcel m9630k0 = c1934f.m9630k0();
        m9630k0.writeString(str);
        c1934f.m9628Q1(m9630k0, 5);
        synchronized (c0872h.f3092r) {
            try {
                if (c0872h.f3089o != null) {
                    c7516d.m13035a(new C3085d(new Status(2001, null, null, null)));
                } else {
                    c0872h.f3089o = c7516d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p155S0.InterfaceC4038e
    /* renamed from: b */
    public int mo2747b(int i8) {
        do {
            C1426f c1426f = (C1426f) this.f47927o;
            c1426f.m3113e(i8);
            i8 = ((BreakIterator) c1426f.f4958e).preceding(i8);
            if (i8 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f47926n).charAt(i8)));
        return i8;
    }

    @Override // p283g6.InterfaceC7513a
    /* renamed from: c */
    public void mo2192c(C0478A c0478a) {
        boolean z8;
        C1095c c1095c;
        BinderC6737q binderC6737q = (BinderC6737q) this.f47926n;
        binderC6737q.getClass();
        boolean m1213e = c0478a.m1213e();
        C1930b c1930b = BinderC6737q.f27156l;
        if (m1213e) {
            Bundle bundle = (Bundle) c0478a.m1212d();
            boolean z9 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            c1930b.m3977b("The module-to-client output switcher flag %s", true != z9 ? "not existed" : "existed");
            if (z9) {
                z8 = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Boolean valueOf = Boolean.valueOf(z8);
                C1095c c1095c2 = (C1095c) this.f47927o;
                Log.i(c1930b.f6967a, c1930b.m3979d("Set up output switcher flags: %b (from module), %b (from CastOptions)", valueOf, Boolean.valueOf(c1095c2.f3886y)));
                boolean z10 = !z8 && c1095c2.f3886y;
                if (binderC6737q.f27157g != null || (c1095c = binderC6737q.f27158h) == null) {
                }
                C6473c c6473c = new C6473c();
                int i8 = Build.VERSION.SDK_INT;
                c6473c.f26050a = i8 >= 30;
                if (i8 >= 30) {
                    c6473c.f26050a = z10;
                }
                boolean z11 = c1095c.f3884w;
                if (i8 >= 30) {
                    c6473c.f26052c = z11;
                }
                boolean z12 = c1095c.f3883v;
                if (i8 >= 30) {
                    c6473c.f26051b = z12;
                }
                C12073H c12073h = new C12073H(c6473c);
                C12068C.m19243b();
                C12112x m19244c = C12068C.m19244c();
                C12073H c12073h2 = m19244c.f51096q;
                m19244c.f51096q = c12073h;
                if (m19244c.m19341f()) {
                    if (m19244c.f51085f == null) {
                        C12095g c12095g = new C12095g(m19244c.f51080a, new C12108t(m19244c));
                        m19244c.f51085f = c12095g;
                        m19244c.m19336a(c12095g, true);
                        m19244c.m19347l();
                        C12082Q c12082q = m19244c.f51083d;
                        c12082q.f50978c.post(c12082q.f50983h);
                    }
                    if ((c12073h2 != null && c12073h2.f50936c) != c12073h.f50936c) {
                        C12095g c12095g2 = m19244c.f51085f;
                        c12095g2.f51055q = m19244c.f51105z;
                        if (!c12095g2.f51056r) {
                            c12095g2.f51056r = true;
                            c12095g2.f51053o.sendEmptyMessage(2);
                        }
                    }
                } else {
                    C12095g c12095g3 = m19244c.f51085f;
                    if (c12095g3 != null) {
                        m19244c.m19344i(c12095g3);
                        m19244c.f51085f = null;
                        C12082Q c12082q2 = m19244c.f51083d;
                        c12082q2.f50978c.post(c12082q2.f50983h);
                    }
                }
                m19244c.f51093n.m19335b(769, c12073h);
                Log.i(c1930b.f6967a, c1930b.m3979d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(binderC6737q.f27161k), Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12)));
                if (z11) {
                    C6749t c6749t = binderC6737q.f27160j;
                    AbstractC3556s.m6544e(c6749t);
                    C6733p c6733p = new C6733p(c6749t);
                    C12068C.m19243b();
                    C12068C.m19244c().f51075B = c6733p;
                    C6598H0.m11815a(EnumC6706i0.f27077X);
                    return;
                }
                return;
            }
        }
        z8 = true;
        Boolean valueOf2 = Boolean.valueOf(z8);
        C1095c c1095c22 = (C1095c) this.f47927o;
        Log.i(c1930b.f6967a, c1930b.m3979d("Set up output switcher flags: %b (from module), %b (from CastOptions)", valueOf2, Boolean.valueOf(c1095c22.f3886y)));
        if (z8) {
        }
        if (binderC6737q.f27157g != null) {
        }
    }

    @Override // p155S0.InterfaceC4038e
    /* renamed from: e */
    public int mo2748e(int i8) {
        do {
            C1426f c1426f = (C1426f) this.f47927o;
            c1426f.m3113e(i8);
            i8 = ((BreakIterator) c1426f.f4958e).following(i8);
            if (i8 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f47926n).charAt(i8 - 1)));
        return i8;
    }

    @Override // p067H5.InterfaceC1474a
    /* renamed from: f */
    public void mo3161f(Bitmap bitmap) {
        C2770w c2770w = (C2770w) this.f47926n;
        c2770w.f9799o = bitmap;
        C1480g c1480g = (C1480g) this.f47927o;
        c1480g.f5171l = c2770w;
        c1480g.m3164b();
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: g */
    public EGLContext mo5049g(EGLDisplay eGLDisplay, int i8, int[] iArr) {
        EGLContext m9336i = AbstractC5619b.m9336i((EGLContext) this.f47926n, eGLDisplay, i8, iArr);
        ((ArrayList) this.f47927o).add(m9336i);
        return m9336i;
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: h */
    public C10162B mo16768h(C11120v0 c11120v0, C11114t0 c11114t0, C11112s1 c11112s1, Bundle bundle) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: j */
    public InterfaceFutureC10167G mo16769j(C11120v0 c11120v0, C11114t0 c11114t0, C8354n0 c8354n0) {
        AbstractC5444k.m9028h(c11120v0, "mediaSession");
        AbstractC5444k.m9028h(c11114t0, "controller");
        AbstractC5444k.m9028h(c8354n0, "mediaItems");
        C3260C1 c3260c1 = ((PlaybackService) this.f47926n).f26584u;
        C4481k c4481k = c3260c1 != null ? c3260c1.f11765a : null;
        if (c4481k != null && PlaybackService.f26566W == c4481k) {
            PlaybackService playbackService = (PlaybackService) this.f47926n;
            if (!c8354n0.isEmpty()) {
                Iterator<E> it = c8354n0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C4662M c4662m = (C4662M) it.next();
                    C3359b0 c3359b0 = playbackService.f26583t;
                    if (c3359b0 == null) {
                        AbstractC5444k.m9032l("audioSelector");
                        throw null;
                    }
                    if (!c3359b0.m5996j(c4662m)) {
                        PlaybackService playbackService2 = (PlaybackService) this.f47926n;
                        C7402D c7402d = playbackService2.f26582s;
                        if (c7402d == null) {
                            AbstractC5444k.m9032l("player");
                            throw null;
                        }
                        playbackService2.m11593l(c4481k, c7402d, (C3411l2) this.f47927o);
                        PlaybackService playbackService3 = (PlaybackService) this.f47926n;
                        playbackService3.m11590i("new item requires local track selection", playbackService3.f26581L);
                    }
                }
            }
        }
        return AbstractC10980c.m17921b(c8354n0);
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: k */
    public C4719w mo5053k(int i8, int i9, int i10) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        AbstractC5619b.m9331d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        AbstractC5619b.m9331d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i8, 0);
        AbstractC5619b.m9331d();
        return new C4719w(i8, iArr[0], i9, i10);
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: l */
    public EGLSurface mo5054l(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return AbstractC5619b.m9337j(eGLContext, eGLDisplay);
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: m */
    public void mo5055m(EGLDisplay eGLDisplay) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f47927o;
            if (i8 >= arrayList.size()) {
                return;
            }
            AbstractC5619b.m9340m((EGLContext) arrayList.get(i8), eGLDisplay);
            i8++;
        }
    }

    @Override // p155S0.InterfaceC4038e
    /* renamed from: n */
    public int mo2749n(int i8) {
        CharSequence charSequence;
        do {
            C1426f c1426f = (C1426f) this.f47927o;
            c1426f.m3113e(i8);
            i8 = ((BreakIterator) c1426f.f4958e).following(i8);
            if (i8 != -1) {
                charSequence = (CharSequence) this.f47926n;
                if (i8 == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i8)));
        return i8;
    }

    @Override // p155S0.InterfaceC4038e
    /* renamed from: o */
    public int mo2750o(int i8) {
        do {
            C1426f c1426f = (C1426f) this.f47927o;
            c1426f.m3113e(i8);
            i8 = ((BreakIterator) c1426f.f4958e).preceding(i8);
            if (i8 == -1 || i8 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f47926n).charAt(i8 - 1)));
        return i8;
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: p */
    public C11108r0 mo16770p(C11120v0 c11120v0, C11114t0 c11114t0) {
        return new C11108r0(C11108r0.f47277e, C11108r0.f47278f, null, null);
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: q */
    public boolean mo16771q(C11120v0 c11120v0, C11114t0 c11114t0, Intent intent) {
        KeyEvent keyEvent;
        InterfaceC4684e0 interfaceC4684e0;
        Object parcelableExtra;
        AbstractC5444k.m9028h(c11120v0, "session");
        AbstractC5444k.m9028h(intent, "intent");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableExtra = intent.getParcelableExtra("android.intent.extra.KEY_EVENT", KeyEvent.class);
            keyEvent = (KeyEvent) parcelableExtra;
        } else {
            keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        }
        if (((keyEvent != null && keyEvent.getKeyCode() == 126) || ((keyEvent != null && keyEvent.getKeyCode() == 85) || (keyEvent != null && keyEvent.getKeyCode() == 79))) && PlaybackService.f26568Y && ((interfaceC4684e0 = PlaybackService.f26566W) == null || !interfaceC4684e0.mo5673N())) {
            C3057n0.f11008a.m5415e("PlaybackService ignored background media-button resume key=" + (keyEvent != null ? Integer.valueOf(keyEvent.getKeyCode()) : null));
            return true;
        }
        if (c11120v0.f47328a.m17998f() != null) {
            return false;
        }
        InterfaceC4684e0 m18377d = c11120v0.m18377d();
        AbstractC5444k.m9027g(m18377d, "getPlayer(...)");
        if (keyEvent == null || keyEvent.getAction() != 0) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 79) {
            if (keyCode == 126) {
                m18377d.mo5712h();
                return true;
            }
            if (keyCode == 127) {
                m18377d.mo5716j();
                return true;
            }
            switch (keyCode) {
                case 86:
                    m18377d.stop();
                    break;
                case 87:
                    m18377d.mo5652C0();
                    break;
                case 88:
                    m18377d.mo5668K0();
                    break;
                case 89:
                    m18377d.mo5660G0();
                    break;
                case 90:
                    m18377d.mo5654D0();
                    break;
            }
            return true;
        }
        if (m18377d.mo5673N()) {
            m18377d.mo5716j();
            return true;
        }
        m18377d.mo5712h();
        return true;
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: r */
    public C10173M mo16772r(C11120v0 c11120v0, C11114t0 c11114t0, C8354n0 c8354n0, int i8, long j8) {
        return AbstractC5617G.m9305l0(mo16769j(c11120v0, c11114t0, c8354n0), new C11102p0(i8, j8));
    }

    /* renamed from: s */
    public void m18518s(Object obj, String str) {
        ((ArrayList) this.f47926n).add(AbstractC5147m.m8428G(str, "=", String.valueOf(obj)));
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: t */
    public C10161A mo16773t(C11120v0 c11120v0, C11114t0 c11114t0) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        C10161A c10161a = new C10161A();
        c10161a.m16291o(unsupportedOperationException);
        return c10161a;
    }

    public String toString() {
        switch (this.f47925m) {
            case AbstractC12295c.f51960e /* 15 */:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f47927o.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f47926n;
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    sb.append((String) arrayList.get(i8));
                    if (i8 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 20:
                StringBuilder sb2 = (StringBuilder) this.f47927o;
                if (sb2 != null) {
                    return sb2.toString();
                }
                String str = (String) this.f47926n;
                return str != null ? str : "";
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m18519u(AbstractC0762X abstractC0762X, C0743D c0743d) {
        C10817H c10817h = (C10817H) this.f47926n;
        C0778g0 c0778g0 = (C0778g0) c10817h.get(abstractC0762X);
        if (c0778g0 == null) {
            c0778g0 = C0778g0.m1777a();
            c10817h.put(abstractC0762X, c0778g0);
        }
        c0778g0.f2749c = c0743d;
        c0778g0.f2747a |= 8;
    }

    @Override // p083J5.InterfaceC1941m
    /* renamed from: v */
    public void mo1082v(String str, long j8, int i8, C2967i c2967i, long j9, long j10) {
        int i9;
        if (((InterfaceC1941m) this.f47926n) != null) {
            if (i8 == 2001) {
                C1940l c1940l = (C1940l) this.f47927o;
                Object[] objArr = {Integer.valueOf(c1940l.f6984i)};
                C1930b c1930b = (C1930b) c1940l.f7012b;
                Log.w(c1930b.f6967a, c1930b.m3979d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                while (it.hasNext()) {
                    ((AbstractC1304g) it.next()).mo2191v();
                }
                i9 = 2001;
            } else {
                i9 = i8;
            }
            ((InterfaceC1941m) this.f47926n).mo1082v(str, j8, i9, c2967i, j9, j10);
        }
    }

    /* renamed from: w */
    public void m18520w(char c6) {
        StringBuilder sb = (StringBuilder) this.f47927o;
        if (sb != null) {
            sb.append(c6);
            return;
        }
        if (((String) this.f47926n) == null) {
            this.f47926n = String.valueOf(c6);
            return;
        }
        StringBuilder m7970c = AbstractC4814i.m7970c();
        this.f47927o = m7970c;
        m7970c.append((String) this.f47926n);
        this.f47926n = null;
        ((StringBuilder) this.f47927o).append(c6);
    }

    @Override // p396t3.InterfaceC11105q0
    /* renamed from: x */
    public C10162B mo16775x(C11120v0 c11120v0, C11114t0 c11114t0, String str, AbstractC4686f0 abstractC4686f0) {
        return AbstractC6577C.m11693F(new C11124w1(-6));
    }

    /* renamed from: y */
    public void m18521y(String str) {
        StringBuilder sb = (StringBuilder) this.f47927o;
        if (sb != null) {
            sb.append(str);
            return;
        }
        if (((String) this.f47926n) == null) {
            this.f47926n = str;
            return;
        }
        StringBuilder m7970c = AbstractC4814i.m7970c();
        this.f47927o = m7970c;
        m7970c.append((String) this.f47926n);
        this.f47926n = null;
        ((StringBuilder) this.f47927o).append(str);
    }

    @Override // p083J5.InterfaceC1941m
    /* renamed from: z */
    public void mo1085z(String str, long j8, long j9, long j10) {
        InterfaceC1941m interfaceC1941m = (InterfaceC1941m) this.f47926n;
        if (interfaceC1941m != null) {
            interfaceC1941m.mo1085z(str, j8, j9, j10);
        }
    }

    public /* synthetic */ C11272S(Object obj, int i8, Object obj2) {
        this.f47925m = i8;
        this.f47926n = obj;
        this.f47927o = obj2;
    }

    public /* synthetic */ C11272S(Object obj, boolean z8, Object obj2, int i8) {
        this.f47925m = i8;
        this.f47927o = obj;
        this.f47926n = obj2;
    }

    public /* synthetic */ C11272S(Object obj) {
        this.f47925m = 15;
        this.f47927o = obj;
        this.f47926n = new ArrayList();
    }

    public C11272S(String str, AbstractC1965l abstractC1965l, C2967i c2967i) {
        this.f47925m = 11;
        this.f47927o = str;
        this.f47926n = abstractC1965l;
    }

    public C11272S(Supplier supplier) {
        this.f47925m = 18;
        this.f47927o = supplier;
        this.f47926n = new C4808c(new C4807b(0), 0);
    }

    public C11272S(int i8) {
        this.f47925m = i8;
        switch (i8) {
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.f47926n = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.f47927o = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 17:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                this.f47926n = byteArrayOutputStream;
                this.f47927o = new DataOutputStream(byteArrayOutputStream);
                break;
            case 19:
                this.f47927o = C1157z.f3959m;
                break;
            case 26:
                this.f47926n = EGL14.EGL_NO_CONTEXT;
                this.f47927o = new ArrayList();
                break;
            default:
                this.f47926n = new C10817H(0);
                this.f47927o = new C10833m((Object) null);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11272S(Context context, int i8) {
        this(context, new C5891o(0));
        this.f47925m = i8;
        switch (i8) {
            case 29:
                this.f47926n = context.getApplicationContext();
                break;
            default:
                break;
        }
    }

    public C11272S(Context context, InterfaceC5883g interfaceC5883g) {
        this.f47925m = 22;
        this.f47926n = context.getApplicationContext();
        this.f47927o = interfaceC5883g;
    }

    public C11272S(Handler handler, InterfaceC1211S interfaceC1211S) {
        this.f47925m = 6;
        if (interfaceC1211S != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f47926n = handler;
        this.f47927o = interfaceC1211S;
    }

    public C11272S(EditText editText) {
        this.f47925m = 5;
        this.f47926n = editText;
        C1058i c1058i = new C1058i(editText);
        this.f47927o = c1058i;
        editText.addTextChangedListener(c1058i);
        if (C1050a.f3720b == null) {
            synchronized (C1050a.f3719a) {
                try {
                    if (C1050a.f3720b == null) {
                        C1050a c1050a = new C1050a();
                        try {
                            C1050a.f3721c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C1050a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C1050a.f3720b = c1050a;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C1050a.f3720b);
    }

    public C11272S(C8354n0 c8354n0, int[] iArr) {
        this.f47925m = 21;
        this.f47926n = AbstractC8318Q.m13922p(c8354n0);
        this.f47927o = iArr;
    }

    public C11272S(AbstractServiceC11034O0 abstractServiceC11034O0, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        this.f47925m = 0;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i8 = AbstractC4039a.f14814a;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(abstractServiceC11034O0.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = abstractServiceC11034O0.getPackageManager().queryBroadcastReceivers(intent, 0);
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
                    Log.i("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                }
            }
            if (componentName != null && pendingIntent == null) {
                Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                intent2.setComponent(componentName);
                pendingIntent = PendingIntent.getBroadcast(abstractServiceC11034O0, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 29) {
                this.f47926n = new C11268N(abstractServiceC11034O0, str, bundle);
            } else if (i9 >= 28) {
                this.f47926n = new C11267M(abstractServiceC11034O0, str, bundle);
            } else {
                this.f47926n = new C11266L(abstractServiceC11034O0, str, bundle);
            }
            Looper myLooper = Looper.myLooper();
            m18512S(new C11264J(1), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            ((C11266L) this.f47926n).f47904a.setMediaButtonReceiver(pendingIntent);
            this.f47927o = new C7541b((Context) abstractServiceC11034O0, ((C11266L) this.f47926n).f47906c);
            return;
        }
        throw new IllegalArgumentException("tag must not be null or empty");
    }

    public C11272S(C0061c c0061c) {
        this.f47925m = 8;
        this.f47926n = c0061c;
        this.f47927o = new AtomicBoolean(false);
    }
}
