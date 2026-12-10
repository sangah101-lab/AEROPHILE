
/* =========================
   AEROPHILE - INDEX JS
   TEXT SCRAMBLE EFFECT
========================= */

document.addEventListener("DOMContentLoaded", function () {

    class TextScramble {

        constructor(el) {
            this.el = el;
            this.chars = '!<>-_\\/[]{}—=+*^?#';
            this.update = this.update.bind(this);
        }

        setText(newText) {

            const oldText = this.el.textContent;
            const length = Math.max(
                oldText.length,
                newText.length
            );

            const promise = new Promise(resolve => {
                this.resolve = resolve;
            });

            this.queue = [];

            for (let i = 0; i < length; i++) {

                const from = oldText[i] || '';
                const to = newText[i] || '';

                const start = Math.floor(
                    Math.random() * 80
                );

                const end = start + Math.floor(
                    Math.random() * 80
                );

                this.queue.push({
                    from,
                    to,
                    start,
                    end
                });
            }

            cancelAnimationFrame(this.frameRequest);
            this.frame = 0;
            this.update();

            return promise;
        }

        update() {

            let output = '';
            let complete = 0;

            for (let i = 0; i < this.queue.length; i++) {

                let {
                    from,
                    to,
                    start,
                    end,
                    char
                } = this.queue[i];

                if (this.frame >= end) {

                    complete++;
                    output += this.escapeHTML(to);

                } else if (this.frame >= start) {

                    if (!char || Math.random() < 0.28) {

                        char = this.randomChar();
                        this.queue[i].char = char;
                    }

                    output += '<span class="dud">'
                           + this.escapeHTML(char)
                           + '</span>';

                } else {

                    output += this.escapeHTML(from);
                }
            }

            this.el.innerHTML = output;

            if (complete === this.queue.length) {

                this.resolve();

            } else {

                this.frameRequest =
                    requestAnimationFrame(this.update);

                this.frame++;
            }
        }

        randomChar() {

            return this.chars[
                Math.floor(
                    Math.random() * this.chars.length
                )
            ];
        }

        escapeHTML(text) {

            return String(text)
                .replace(/&/g, '&amp;')
                .replace(/</g, '&lt;')
                .replace(/>/g, '&gt;')
                .replace(/"/g, '&quot;');
        }
    }


    /* =========================
       SCROLL ANIMATION
    ========================= */

    const scrambleElements =
        document.querySelectorAll('.scramble-text');

    if (!scrambleElements.length) {
        return;
    }

    const observer = new IntersectionObserver((entries) => {

        entries.forEach((entry) => {

            if (entry.isIntersecting) {

                const element = entry.target;
                const originalText = element.dataset.text;

                const fx = new TextScramble(element);

                observer.unobserve(element);
                fx.setText(originalText);
            }
        });

    }, {
        threshold: 0.3
    });


    /* =========================
       INITIALIZE
    ========================= */

    scrambleElements.forEach((element) => {

        element.dataset.text =
            element.textContent.trim().replace(/\s+/g, ' ');

        element.textContent = '';

        observer.observe(element);
    });

});
