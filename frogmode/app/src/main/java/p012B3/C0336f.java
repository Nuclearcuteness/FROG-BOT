package p012B3;

import android.graphics.Color;
import java.util.Arrays;
import p334m1.AbstractC10109a;

/* renamed from: B3.f */
/* loaded from: classes3.dex */
public final class C0336f {

    /* renamed from: a */
    public final int f1112a;

    /* renamed from: b */
    public final int f1113b;

    /* renamed from: c */
    public final int f1114c;

    /* renamed from: d */
    public final int f1115d;

    /* renamed from: e */
    public final int f1116e;

    /* renamed from: f */
    public boolean f1117f;

    /* renamed from: g */
    public int f1118g;

    /* renamed from: h */
    public int f1119h;

    /* renamed from: i */
    public float[] f1120i;

    public C0336f(int i8, int i9) {
        this.f1112a = Color.red(i8);
        this.f1113b = Color.green(i8);
        this.f1114c = Color.blue(i8);
        this.f1115d = i8;
        this.f1116e = i9;
    }

    /* renamed from: a */
    public final void m849a() {
        if (this.f1117f) {
            return;
        }
        int i8 = this.f1115d;
        int m16166e = AbstractC10109a.m16166e(4.5f, -1, i8);
        int m16166e2 = AbstractC10109a.m16166e(3.0f, -1, i8);
        if (m16166e != -1 && m16166e2 != -1) {
            this.f1119h = AbstractC10109a.m16169h(-1, m16166e);
            this.f1118g = AbstractC10109a.m16169h(-1, m16166e2);
            this.f1117f = true;
            return;
        }
        int m16166e3 = AbstractC10109a.m16166e(4.5f, -16777216, i8);
        int m16166e4 = AbstractC10109a.m16166e(3.0f, -16777216, i8);
        if (m16166e3 == -1 || m16166e4 == -1) {
            this.f1119h = m16166e != -1 ? AbstractC10109a.m16169h(-1, m16166e) : AbstractC10109a.m16169h(-16777216, m16166e3);
            this.f1118g = m16166e2 != -1 ? AbstractC10109a.m16169h(-1, m16166e2) : AbstractC10109a.m16169h(-16777216, m16166e4);
            this.f1117f = true;
        } else {
            this.f1119h = AbstractC10109a.m16169h(-16777216, m16166e3);
            this.f1118g = AbstractC10109a.m16169h(-16777216, m16166e4);
            this.f1117f = true;
        }
    }

    /* renamed from: b */
    public final float[] m850b() {
        if (this.f1120i == null) {
            this.f1120i = new float[3];
        }
        AbstractC10109a.m16162a(this.f1112a, this.f1113b, this.f1114c, this.f1120i);
        return this.f1120i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0336f.class == obj.getClass()) {
            C0336f c0336f = (C0336f) obj;
            if (this.f1116e == c0336f.f1116e && this.f1115d == c0336f.f1115d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f1115d * 31) + this.f1116e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(C0336f.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.f1115d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(m850b()));
        sb.append("] [Population: ");
        sb.append(this.f1116e);
        sb.append("] [Title Text: #");
        m849a();
        sb.append(Integer.toHexString(this.f1118g));
        sb.append("] [Body Text: #");
        m849a();
        sb.append(Integer.toHexString(this.f1119h));
        sb.append(']');
        return sb.toString();
    }
}
