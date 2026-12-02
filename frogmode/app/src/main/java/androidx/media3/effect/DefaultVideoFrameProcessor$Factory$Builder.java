package androidx.media3.effect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.ScheduledExecutorService;
import p095L.C2770w;
import p270f2.C7107T;
import p270f2.C7154x;

/* loaded from: classes3.dex */
public final class DefaultVideoFrameProcessor$Factory$Builder {

    /* renamed from: a */
    public ScheduledExecutorService f24907a;

    /* renamed from: b */
    public C2770w f24908b;

    /* renamed from: c */
    public C7107T f24909c;

    /* renamed from: d */
    public int f24910d;

    /* renamed from: e */
    public boolean f24911e;

    /* renamed from: f */
    public boolean f24912f;

    /* renamed from: g */
    public boolean f24913g;

    /* renamed from: h */
    public boolean f24914h;

    public C7154x build() {
        return new C7154x(!this.f24912f, this.f24908b, this.f24907a, this.f24909c, this.f24910d, this.f24911e, this.f24913g, this.f24914h);
    }

    @CanIgnoreReturnValue
    public DefaultVideoFrameProcessor$Factory$Builder setEnableReplayableCache(boolean z8) {
        this.f24911e = z8;
        return this;
    }
}
