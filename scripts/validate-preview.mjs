import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import vm from "node:vm";

const html = readFileSync("index.html", "utf8");
const manifest = JSON.parse(readFileSync("manifest.webmanifest", "utf8"));
const serviceWorker = readFileSync("sw.js", "utf8");

assert.match(html, /<html lang="en">/i, "document language must be declared");
assert.match(html, /name="viewport"/i, "mobile viewport must be configured");
assert.match(html, /rel="manifest" href="\.\/manifest\.webmanifest"/i, "PWA manifest must be linked");
assert.match(html, /navigator\.serviceWorker\.register\("\.\/sw\.js"\)/, "service worker must be registered");
assert.match(html, /backdrop-filter:\s*blur\(/, "glass surfaces must use backdrop blur");
assert.match(html, /localStorage\.setItem\(STORE/, "browser tasks must persist locally");
assert.match(html, /data-action="toggle"/, "task completion interaction must exist");
assert.match(html, /data-action="edit"/, "task editing interaction must exist");
assert.match(html, /data-action="delete"/, "task deletion interaction must exist");

const inlineScripts = [...html.matchAll(/<script>([\s\S]*?)<\/script>/gi)];
assert.equal(inlineScripts.length, 1, "expected one inline application script");
for (const [, source] of inlineScripts) new vm.Script(source, { filename: "index.inline.js" });
new vm.Script(serviceWorker, { filename: "sw.js" });

assert.equal(manifest.display, "standalone", "PWA must support standalone launch");
assert.equal(manifest.start_url, "./", "PWA start URL must remain within the GitHub Pages project path");
assert.ok(manifest.icons?.some(icon => icon.src === "./icon.svg"), "PWA icon must be declared");

console.log("Preview static checks passed: HTML contract, inline JavaScript syntax, service-worker syntax and PWA manifest.");
