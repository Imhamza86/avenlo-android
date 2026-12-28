import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import vm from "node:vm";

const html = readFileSync("index.html", "utf8");
const manifest = JSON.parse(readFileSync("manifest.webmanifest", "utf8"));
const serviceWorker = readFileSync("sw.js", "utf8");

assert.match(html, /<html lang="en">/i, "document language must be declared");
assert.match(html, /name="viewport"[^>]*viewport-fit=cover/i, "mobile safe-area viewport must be configured");
assert.match(html, /rel="manifest" href="\.\/manifest\.webmanifest"/i, "PWA manifest must be linked");
assert.match(html, /role="dialog" aria-modal="true"/, "task editor must be an accessible modal");
assert.ok(html.includes('navigator.serviceWorker.register("./sw.js")'), "service worker must be registered");
assert.match(html, /\.inert=true/, "background content must be isolated while the editor is open");
assert.match(html, /aria-valuenow/, "daily progress must expose progress semantics");
assert.match(html, /id="addTaskButton"/, "add-task action must exist");
assert.match(html, /data-action="toggle"/, "task completion and reopening must exist");
assert.match(html, /data-action="edit"/, "task editing must exist");
assert.match(html, /id="resetButton"/, "preview data reset must be available");
assert.match(html, /localStorage\.setItem\(STORAGE_KEY/, "browser tasks must persist locally");
assert.match(html, /localStorage\.getItem\(STORAGE_KEY/, "browser tasks must hydrate from local storage");
assert.match(html, /MAX_TITLE_LENGTH=120/, "title validation must match native 120-character limit");
assert.match(html, /prefers-reduced-motion:reduce/, "reduced-motion preferences must be respected");
assert.match(html, /prefers-reduced-transparency:reduce/, "reduced-transparency fallback must exist");
assert.match(html, /visualViewport\.addEventListener\("resize"/, "editor must respond to mobile keyboard viewport changes");
assert.match(html, /Math\.min\(viewport\.height,layoutHeight/, "visual viewport height must be bounded to the layout viewport");
assert.match(html, /height:calc\(var\(--visual-height,100dvh\) - 4px\)/, "editor overlay must remain inside the keyboard-reduced viewport");
assert.match(html, /safe-area-inset-bottom/, "bottom actions must respect the device safe area");
assert.doesNotMatch(html, /data-view="(planner|insights|library)"/, "unimplemented destinations must not appear");
assert.doesNotMatch(html, /data-action="delete"/, "preview must not expose task deletion outside the native Today scope");
assert.doesNotMatch(html, /@import|fonts\.googleapis\.com/, "app shell must not depend on remote font downloads");

const inlineScripts = [...html.matchAll(/<script>([\s\S]*?)<\/script>/gi)];
assert.equal(inlineScripts.length, 1, "expected one inline application script");
for (const [, source] of inlineScripts) new vm.Script(source, { filename: "index.inline.js" });
new vm.Script(serviceWorker, { filename: "sw.js" });

assert.equal(manifest.display, "standalone", "PWA must support standalone launch");
assert.equal(manifest.start_url, "./", "PWA start URL must remain within the GitHub Pages project path");
assert.equal(manifest.scope, "./", "PWA scope must remain within the GitHub Pages project path");
assert.ok(manifest.icons?.some(icon => icon.src === "./icon.svg"), "PWA icon must be declared");

assert.match(html, /--accent:#c3b4ff/, "original Avenlo violet accent must remain restrained and semantic");
assert.match(html, /--accent-soft:#9ce6de/, "original Avenlo aqua accent must remain available for secondary state and light");
assert.match(html, /\.task-row\{display:grid/, "tasks must use the unboxed typographic list layout");
assert.doesNotMatch(html, /\.task-row\{[^}]*backdrop-filter/, "task rows must not be glass cards");
assert.doesNotMatch(html, /\.task-row\.is-completed\{opacity:/, "completed tasks must remain readable without dimming the whole row");
assert.match(html, /\.field:focus-visible\{outline:none\}/, "editor focus must use the field underline rather than a generic box outline");
assert.match(html, /class="progress-block"/, "progress must use the compact integrated instrument");

console.log("Avenlo Today preview checks passed: Quiet Instrument layout, mobile contract, native task scope, accessibility, reduced motion/transparency, inline JavaScript, service worker and PWA manifest.");
