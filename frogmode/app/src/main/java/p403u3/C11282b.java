package p403u3;

import android.media.AudioAttributes;
import org.chromium.net.C10375b;

/* renamed from: u3.b */
/* loaded from: classes3.dex */
public final class C11282b extends C10375b {
    @Override // org.chromium.net.C10375b
    /* renamed from: I */
    public final C11280a mo16614I() {
        return new C11284c(((AudioAttributes.Builder) this.f44270n).build());
    }

    @Override // org.chromium.net.C10375b
    /* renamed from: b0 */
    public final C10375b mo16631b0(int i8) {
        ((AudioAttributes.Builder) this.f44270n).setUsage(i8);
        return this;
    }

    @Override // org.chromium.net.C10375b
    /* renamed from: c0 */
    public final void mo16632c0(int i8) {
        ((AudioAttributes.Builder) this.f44270n).setUsage(i8);
    }
}
