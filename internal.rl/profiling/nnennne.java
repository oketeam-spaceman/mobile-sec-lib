package com.threatmetrix.internal.rl.profiling;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nnennne {
    private static final String iiii0069ii = nnnnnen.yy0079y0079y0079(nnennne.class);
    private final ReentrantReadWriteLock i006900690069iii = new ReentrantReadWriteLock();
    private volatile boolean i0069ii0069ii = false;
    private volatile boolean ii0069i0069ii = false;
    private volatile boolean i00690069i0069ii = false;
    private volatile boolean iii00690069ii = false;
    private volatile boolean i0069i00690069ii = false;
    private volatile boolean ii006900690069ii = false;

    @Nullable
    private CountDownLatch i0069006900690069ii = null;

    @Nullable
    private CountDownLatch iiiii0069i = null;

    private CountDownLatch j006Aj006A006Aj006A(boolean z) {
        this.i006900690069iii.readLock().lock();
        try {
            if (this.i0069i00690069ii && this.iiiii0069i != null && (!z || this.ii006900690069ii)) {
                return this.iiiii0069i;
            }
            this.i006900690069iii.readLock().unlock();
            return null;
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean j006A006A006A006Aj006A() {
        boolean z;
        this.i006900690069iii.readLock().lock();
        try {
            CountDownLatch countDownLatch = this.i0069006900690069ii;
            if (!this.i0069ii0069ii || countDownLatch == null) {
                z = false;
            } else if (countDownLatch.getCount() == 0) {
                z = true;
            }
            return z;
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }

    public boolean j006A006A006Aj006A006A() {
        this.i006900690069iii.writeLock().lock();
        try {
            if (this.i0069ii0069ii) {
                this.i006900690069iii.writeLock().unlock();
                return false;
            }
            this.i0069ii0069ii = true;
            this.i0069006900690069ii = new CountDownLatch(1);
            return true;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean j006A006Aj006A006A006A(boolean z, @Nullable Long l2) throws InterruptedException {
        CountDownLatch countDownLatchJ006Aj006A006Aj006A = j006Aj006A006Aj006A(z);
        boolean zAwait = true;
        if (countDownLatchJ006Aj006A006Aj006A == null) {
            return true;
        }
        nnnnnen.y00790079y0079y0079(iiii0069ii, "waitForScan: Waiting for scan to complete");
        try {
            if (l2 == null) {
                countDownLatchJ006Aj006A006Aj006A.await();
            } else {
                zAwait = countDownLatchJ006Aj006A006Aj006A.await(l2.longValue(), TimeUnit.MILLISECONDS);
            }
            return zAwait;
        } catch (InterruptedException unused) {
            nnnnnen.y00790079y0079y0079(iiii0069ii, "waitForScan was interrupted");
            return false;
        }
    }

    public void j006A006Aj006Aj006A() {
        this.i006900690069iii.writeLock().lock();
        try {
            this.ii0069i0069ii = false;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean j006A006Ajj006A006A(boolean z) {
        CountDownLatch countDownLatchJ006Aj006A006Aj006A = j006Aj006A006Aj006A(z);
        return countDownLatchJ006Aj006A006Aj006A != null && countDownLatchJ006Aj006A006Aj006A.getCount() > 0;
    }

    public boolean j006Aj006Aj006A006A() {
        this.i006900690069iii.writeLock().lock();
        try {
            if (this.i00690069i0069ii) {
                this.i006900690069iii.writeLock().unlock();
                return false;
            }
            this.i00690069i0069ii = true;
            return true;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean j006Ajj006A006A006A(boolean z) {
        this.i006900690069iii.writeLock().lock();
        try {
            if (!this.i0069i00690069ii) {
                if (!this.iii00690069ii) {
                    this.i0069i00690069ii = true;
                    this.iiiii0069i = new CountDownLatch(1);
                    this.ii006900690069ii = z;
                    return true;
                }
                nnnnnen.y00790079y0079y0079(iiii0069ii, "startScanning: aborted, marked as cancelled");
                this.iii00690069ii = false;
            }
            return false;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean j006Ajj006Aj006A() {
        this.i006900690069iii.writeLock().lock();
        try {
            if (!this.iii00690069ii) {
                return false;
            }
            this.iii00690069ii = false;
            this.i006900690069iii.writeLock().unlock();
            return true;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean j006Ajjj006A006A() {
        this.i006900690069iii.readLock().lock();
        try {
            return this.i0069ii0069ii;
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }

    public boolean jj006A006A006Aj006A() {
        this.i006900690069iii.readLock().lock();
        try {
            return this.i00690069i0069ii;
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }

    public boolean jj006A006Aj006A006A() {
        nnnnnen.y00790079y0079y0079(iiii0069ii, "Attempting to cancel scanPackages");
        this.i006900690069iii.writeLock().lock();
        try {
            if (this.iii00690069ii) {
                this.i006900690069iii.writeLock().unlock();
                return false;
            }
            this.iii00690069ii = true;
            return this.i0069i00690069ii;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean jj006Aj006A006A006A(int i2) throws InterruptedException {
        CountDownLatch countDownLatch;
        boolean zAwait;
        this.i006900690069iii.readLock().lock();
        try {
            boolean z = false;
            if (!this.i0069ii0069ii || (countDownLatch = this.i0069006900690069ii) == null) {
                nnnnnen.y00790079y0079y0079(iiii0069ii, "init not in progress, nothing to wait for");
                return false;
            }
            this.i006900690069iii.readLock().unlock();
            String str = iiii0069ii;
            nnnnnen.y00790079y0079y0079(str, "Waiting for init to complete");
            try {
                zAwait = countDownLatch.await(i2, TimeUnit.MILLISECONDS);
                if (!zAwait) {
                    try {
                        nnnnnen.y007900790079yy0079(str, "Timed out waiting for init to complete");
                    } catch (InterruptedException e2) {
                        e = e2;
                        nnnnnen.yyyy0079y0079(iiii0069ii, "Waiting for init to complete interrupted", e);
                        this.i006900690069iii.readLock().lock();
                        if (this.i0069ii0069ii) {
                            z = true;
                        }
                        return z;
                    }
                }
            } catch (InterruptedException e3) {
                e = e3;
                zAwait = false;
            }
            this.i006900690069iii.readLock().lock();
            try {
                if (this.i0069ii0069ii && zAwait) {
                    z = true;
                }
                return z;
            } finally {
            }
        } finally {
        }
    }

    public void jj006Aj006Aj006A(boolean z) {
        this.i006900690069iii.readLock().lock();
        try {
            this.i0069ii0069ii = z;
            CountDownLatch countDownLatch = this.i0069006900690069ii;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }

    public boolean jj006Ajj006A006A() {
        this.i006900690069iii.readLock().lock();
        try {
            return this.ii0069i0069ii;
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }

    public void jjj006A006Aj006A() {
        CountDownLatch countDownLatch;
        this.i006900690069iii.readLock().lock();
        try {
            if (this.i0069i00690069ii) {
                this.i0069i00690069ii = false;
                this.iii00690069ii = false;
                this.ii006900690069ii = false;
                countDownLatch = this.iiiii0069i;
            } else {
                countDownLatch = null;
            }
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }

    public void jjj006Aj006A006A() {
        this.i006900690069iii.writeLock().lock();
        try {
            this.i0069ii0069ii = false;
            this.ii0069i0069ii = false;
            this.i0069i00690069ii = false;
            this.ii006900690069ii = false;
            this.iii00690069ii = false;
            this.i00690069i0069ii = false;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean jjjj006A006A006A() {
        this.i006900690069iii.writeLock().lock();
        try {
            if (this.ii0069i0069ii) {
                return false;
            }
            this.ii0069i0069ii = true;
            this.i00690069i0069ii = false;
            return true;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean jjjj006Aj006A() {
        this.i006900690069iii.writeLock().lock();
        try {
            if (!this.i00690069i0069ii) {
                return false;
            }
            this.i00690069i0069ii = false;
            this.i006900690069iii.writeLock().unlock();
            return true;
        } finally {
            this.i006900690069iii.writeLock().unlock();
        }
    }

    public boolean jjjjj006A006A() {
        this.i006900690069iii.readLock().lock();
        try {
            CountDownLatch countDownLatch = this.i0069ii0069ii ? this.i0069006900690069ii : null;
            return countDownLatch != null && countDownLatch.getCount() > 0;
        } finally {
            this.i006900690069iii.readLock().unlock();
        }
    }
}