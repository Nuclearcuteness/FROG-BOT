package p411v3;

import org.chromium.net.C10375b;
import p129P.AbstractC3489c;
import p301i6.C8315N;
import p301i6.C8354n0;

/* renamed from: v3.A */
/* loaded from: classes3.dex */
public final class C11465A {

    /* renamed from: a */
    public final C8354n0 f48698a;

    public C11465A(C10375b c10375b) {
        this.f48698a = ((C8315N) c10375b.f44270n).m13918i();
        AbstractC3489c.m6488y("The sequence must contain at least one EditedMediaItem.", !r3.isEmpty());
        AbstractC3489c.m6488y("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", !C11534z.m18809c(((C11534z) r3.get(0)).f49111a));
    }

    /* renamed from: a */
    public final boolean m18690a() {
        int i8 = 0;
        while (true) {
            C8354n0 c8354n0 = this.f48698a;
            if (i8 >= c8354n0.f35982p) {
                return false;
            }
            if (C11534z.m18809c(((C11534z) c8354n0.get(i8)).f49111a)) {
                return true;
            }
            i8++;
        }
    }
}
