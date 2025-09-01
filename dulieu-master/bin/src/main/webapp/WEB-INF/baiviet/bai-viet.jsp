<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<style id="litespeed-optm-css-rules">
.screen-reader-text {
	border: 0;
	clip: rect(1px, 1px, 1px, 1px);
	-webkit-clip-path: inset(50%);
	clip-path: inset(50%);
	height: 1px;
	margin: -1px;
	overflow: hidden;
	overflow-wrap: normal !important;
	word-wrap: normal !important;
	padding: 0;
	position: absolute !important;
	width: 1px
}

#message-purchased {
	border: 0 none;
	border-radius: 0;
	bottom: 20px;
	display: none;
	font-family: tahoma, sans-serif;
	left: 20px;
	position: fixed;
	right: auto !important;
	text-align: left;
	top: auto !important;
	width: auto;
	z-index: 99999;
	align-items: center;
	flex-direction: row
}

@media screen and (max-width: 767px) {
	body #message-purchased {
		bottom: 10px !important;
		box-sizing: border-box;
		left: 10px !important;
		right: 10px !important;
		top: auto !important
	}
}

html {
	font-family: sans-serif;
	-ms-text-size-adjust: 100%;
	-webkit-text-size-adjust: 100%
}

body {
	margin: 0
}

article, aside, header, main {
	display: block
}

a {
	background-color: transparent
}

strong {
	font-weight: inherit
}

strong {
	font-weight: bolder
}

img {
	border-style: none
}

button, input, select {
	font: inherit
}

button, input, select {
	overflow: visible
}

button, select {
	text-transform: none
}

button, [type=submit] {
	-webkit-appearance: button
}

button::-moz-focus-inner, input::-moz-focus-inner {
	border: 0;
	padding: 0
}

button:-moz-focusring, input:-moz-focusring {
	outline: 1px dotted ButtonText
}

[type=checkbox] {
	-webkit-box-sizing: border-box;
	box-sizing: border-box;
	padding: 0
}

[type=search] {
	-webkit-appearance: textfield
}

[type=search]::-webkit-search-cancel-button, [type=search]::-webkit-search-decoration
	{
	-webkit-appearance: none
}

*, *:before, *:after {
	-webkit-box-sizing: border-box;
	box-sizing: border-box
}

html {
	-webkit-box-sizing: border-box;
	box-sizing: border-box;
	background-attachment: fixed
}

body {
	color: #777;
	scroll-behavior: smooth;
	-webkit-font-smoothing: antialiased;
	-moz-osx-font-smoothing: grayscale
}

img {
	max-width: 100%;
	height: auto;
	display: inline-block;
	vertical-align: middle
}

a, button, input {
	-ms-touch-action: manipulation;
	touch-action: manipulation
}

.col {
	position: relative;
	margin: 0;
	padding: 0 15px 30px;
	width: 100%
}

@media screen and (max-width: 849px) {
	.col {
		padding-bottom: 30px
	}
}

@media screen and (min-width: 850px) {
	.row-divided>.col+.col:not(.large-12) {
		border-left: 1px solid #ececec
	}
}

@media screen and (min-width: 850px) {
	.large-3 {
		max-width: 25%;
		-ms-flex-preferred-size: 25%;
		flex-basis: 25%
	}
	.large-9 {
		max-width: 75%;
		-ms-flex-preferred-size: 75%;
		flex-basis: 75%
	}
	.large-12 {
		max-width: 100%;
		-ms-flex-preferred-size: 100%;
		flex-basis: 100%
	}
}

body, .container, .row {
	width: 100%;
	margin-left: auto;
	margin-right: auto
}

.container {
	padding-left: 15px;
	padding-right: 15px
}

.container, .row {
	max-width: 1080px
}

.row.row-large {
	max-width: 1110px
}

.flex-row {
	-js-display: flex;
	display: -webkit-box;
	display: -ms-flexbox;
	display: flex;
	-webkit-box-orient: horizontal;
	-webkit-box-direction: normal;
	-ms-flex-flow: row nowrap;
	flex-flow: row nowrap;
	-webkit-box-align: center;
	-ms-flex-align: center;
	align-items: center;
	-webkit-box-pack: justify;
	-ms-flex-pack: justify;
	justify-content: space-between;
	width: 100%
}

.header .flex-row {
	height: 100%
}

.flex-col {
	max-height: 100%
}

.flex-grow {
	-webkit-box-flex: 1;
	-ms-flex: 1;
	flex: 1;
	-ms-flex-negative: 1;
	-ms-flex-preferred-size: auto !important
}

.flex-center {
	margin: 0 auto
}

.flex-left {
	margin-right: auto
}

.flex-right {
	margin-left: auto
}

.flex-has-center>.flex-row>.flex-col:not(.flex-center) {
	-webkit-box-flex: 1;
	-ms-flex: 1;
	flex: 1
}

@media all and (-ms-high-contrast: none) {
	.nav>li>a>i {
		top: -1px
	}
}

.row {
	width: 100%;
	-js-display: flex;
	display: -webkit-box;
	display: -ms-flexbox;
	display: flex;
	-webkit-box-orient: horizontal;
	-webkit-box-direction: normal;
	-ms-flex-flow: row wrap;
	flex-flow: row wrap
}

@media screen and (min-width: 850px) {
	.row-large {
		padding-left: 0;
		padding-right: 0
	}
	.row-large>.col {
		padding: 0 30px 30px;
		margin-bottom: 0
	}
}

.nav-dropdown {
	position: absolute;
	min-width: 260px;
	max-height: 0;
	z-index: 9;
	padding: 20px 0 20px;
	opacity: 0;
	margin: 0;
	color: #777;
	background-color: #fff;
	text-align: left;
	display: table;
	left: -99999px
}

.nav-dropdown:after {
	visibility: hidden;
	display: block;
	content: "";
	clear: both;
	height: 0
}

.nav-dropdown li {
	display: block;
	margin: 0;
	vertical-align: top
}

.nav-dropdown>li>a {
	width: auto;
	display: block;
	padding: 10px 20px;
	line-height: 1.3
}

.nav-dropdown>li:last-child:not(.nav-dropdown-col)>a {
	border-bottom: 0 !important
}

.nav-dropdown.dropdown-uppercase>li>a {
	text-transform: uppercase;
	font-size: .85em
}

.nav-dropdown.nav-dropdown-bold>li>a {
	margin: 0 10px;
	padding-left: 10px;
	border-radius: 10px;
	padding-right: 5px
}

.nav-dropdown-has-arrow li.has-dropdown:after, .nav-dropdown-has-arrow li.has-dropdown:before
	{
	bottom: -2px;
	z-index: 10;
	opacity: 0;
	left: 50%;
	border: solid transparent;
	content: '';
	height: 0;
	width: 0;
	position: absolute
}

.nav-dropdown-has-arrow li.has-dropdown:after {
	border-color: rgba(221, 221, 221, 0);
	border-bottom-color: #fff;
	border-width: 8px;
	margin-left: -8px
}

.nav-dropdown-has-arrow li.has-dropdown:before {
	z-index: -999;
	border-width: 11px;
	margin-left: -11px
}

.nav-dropdown-has-shadow .nav-dropdown {
	-webkit-box-shadow: 1px 1px 15px rgba(0, 0, 0, .15);
	box-shadow: 1px 1px 15px rgba(0, 0, 0, .15)
}

.nav-dropdown-has-arrow.nav-dropdown-has-border li.has-dropdown:before {
	border-bottom-color: #ddd
}

.nav-dropdown-has-border .nav-dropdown {
	border: 2px solid #ddd
}

.nav p {
	margin: 0;
	padding-bottom: 0
}

.nav, .nav ul:not(.nav-dropdown) {
	margin: 0;
	padding: 0
}

.nav {
	width: 100%;
	position: relative;
	display: inline-block;
	display: -webkit-box;
	display: -ms-flexbox;
	display: flex;
	-webkit-box-orient: horizontal;
	-webkit-box-direction: normal;
	-ms-flex-flow: row wrap;
	flex-flow: row wrap;
	-webkit-box-align: center;
	-ms-flex-align: center;
	align-items: center
}

.nav>li {
	display: inline-block;
	list-style: none;
	margin: 0;
	padding: 0;
	position: relative;
	margin: 0 7px
}

.nav>li>a {
	padding: 10px 0;
	display: inline-block;
	display: -webkit-inline-box;
	display: -ms-inline-flexbox;
	display: inline-flex;
	-ms-flex-wrap: wrap;
	flex-wrap: wrap;
	-webkit-box-align: center;
	-ms-flex-align: center;
	align-items: center
}

.nav-small .nav>li>a {
	vertical-align: top;
	padding-top: 5px;
	padding-bottom: 5px;
	font-weight: 400
}

.nav-small.nav>li.html {
	font-size: .75em
}

.nav-center {
	-webkit-box-pack: center;
	-ms-flex-pack: center;
	justify-content: center
}

.nav-left {
	-webkit-box-pack: start;
	-ms-flex-pack: start;
	justify-content: flex-start
}

.nav-right {
	-webkit-box-pack: end;
	-ms-flex-pack: end;
	justify-content: flex-end
}

@media ( max-width : 849px) {
	.medium-nav-center {
		-webkit-box-pack: center;
		-ms-flex-pack: center;
		justify-content: center
	}
}

.nav>li>a, .nav-dropdown>li>a {
	color: rgba(102, 102, 102, .85)
}

.nav-dropdown>li>a {
	display: block
}

.nav li:first-child {
	margin-left: 0 !important
}

.nav li:last-child {
	margin-right: 0 !important
}

.nav-uppercase>li>a {
	letter-spacing: .02em;
	text-transform: uppercase;
	font-weight: bolder
}

@media ( min-width : 850px) {
	.nav-divided>li {
		margin: 0 .7em
	}
	.nav-divided>li+li>a:after {
		content: "";
		position: absolute;
		top: 50%;
		width: 1px;
		border-left: 1px solid rgba(0, 0, 0, .1);
		height: 15px;
		margin-top: -7px;
		left: -1em
	}
}

li.html form, li.html select, li.html input {
	margin: 0
}

.nav-line-grow>li>a:before {
	content: " ";
	position: absolute;
	top: 0;
	left: 50%;
	-webkit-transform: translateX(-50%);
	-ms-transform: translateX(-50%);
	transform: translateX(-50%);
	width: 100%;
	background-color: #446084;
	opacity: 0;
	height: 3px
}

.nav-line-grow>li>a:before {
	width: 0
}

.nav.nav-vertical {
	-webkit-box-orient: vertical;
	-webkit-box-direction: normal;
	-ms-flex-flow: column;
	flex-flow: column
}

.nav.nav-vertical li {
	list-style: none;
	margin: 0;
	width: 100%
}

.nav-vertical li li {
	font-size: 1em;
	padding-left: .5em
}

.nav-vertical>li {
	display: -webkit-box;
	display: -ms-flexbox;
	display: flex;
	-webkit-box-orient: horizontal;
	-webkit-box-direction: normal;
	-ms-flex-flow: row wrap;
	flex-flow: row wrap;
	-webkit-box-align: center;
	-ms-flex-align: center;
	align-items: center
}

.nav-vertical>li ul {
	width: 100%
}

.nav-vertical>li>ul>li a, .nav-vertical>li>a {
	display: -webkit-box;
	display: -ms-flexbox;
	display: flex;
	-webkit-box-align: center;
	-ms-flex-align: center;
	align-items: center;
	width: auto;
	-webkit-box-flex: 1;
	-ms-flex-positive: 1;
	flex-grow: 1
}

.nav-vertical>li.html {
	padding-top: 1em;
	padding-bottom: 1em
}

.nav-vertical>li>ul li a {
	color: #666
}

.nav-vertical>li>ul {
	margin: 0 0 2em;
	padding-left: 1em
}

.nav .children {
	position: fixed;
	opacity: 0;
	left: -99999px;
	-webkit-transform: translateX(-10px);
	-ms-transform: translateX(-10px);
	transform: translateX(-10px)
}

.nav-sidebar.nav-vertical>li+li {
	border-top: 1px solid #ececec
}

.nav-vertical>li+li {
	border-top: 1px solid #ececec
}

.text-center .nav-vertical li {
	border: 0
}

.text-center .nav-vertical li li {
	padding-left: 0
}

.nav-vertical .social-icons {
	display: block;
	width: 100%
}

.badge {
	display: table;
	z-index: 20;
	height: 2.8em;
	width: 2.8em;
	-webkit-backface-visibility: hidden;
	backface-visibility: hidden
}

.badge.top {
	left: 0
}

.badge-inner {
	display: table-cell;
	vertical-align: middle;
	text-align: center;
	width: 100%;
	height: 100%;
	background-color: #446084;
	line-height: .85;
	color: #fff;
	font-weight: bolder;
	padding: 2px;
	white-space: nowrap
}

.badge-outline .badge-inner {
	color: #446084;
	background-color: #fff;
	border: 2px solid currentColor
}

.badge-outline {
	margin-left: -.4em
}

.button, button {
	position: relative;
	display: inline-block;
	background-color: transparent;
	text-transform: uppercase;
	font-size: .97em;
	letter-spacing: .03em;
	font-weight: bolder;
	text-align: center;
	color: currentColor;
	text-decoration: none;
	border: 1px solid transparent;
	vertical-align: middle;
	border-radius: 0;
	margin-top: 0;
	margin-right: 1em;
	text-shadow: none;
	line-height: 2.4em;
	min-height: 2.5em;
	padding: 0 1.2em;
	max-width: 100%;
	text-rendering: optimizeLegibility;
	-webkit-box-sizing: border-box;
	box-sizing: border-box
}

.button span {
	display: inline-block;
	line-height: 1.6
}

.button.is-outline {
	line-height: 2.19em
}

.button {
	color: #fff;
	background-color: #446084;
	background-color: var(- -primary-color);
	border-color: rgba(0, 0, 0, .05)
}

.button.is-outline {
	border: 2px solid currentColor;
	background-color: transparent
}

.is-outline {
	color: silver
}

.primary {
	background-color: #446084
}

.primary.is-outline {
	color: #446084
}

.secondary {
	background-color: #d26e4b
}

.text-center .button:first-of-type {
	margin-left: 0 !important
}

.text-center .button:last-of-type {
	margin-right: 0 !important
}

.header-button {
	display: inline-block
}

.header-button .button {
	margin: 0
}

.flex-col button, .flex-col .button, .flex-col input {
	margin-bottom: 0
}

.is-divider {
	height: 3px;
	display: block;
	background-color: rgba(0, 0, 0, .1);
	margin: 1em 0 1em;
	width: 100%;
	max-width: 30px
}

.widget .is-divider {
	margin-top: .66em
}

form {
	margin-bottom: 0
}

input[type=search], input[type=text], input[type=password], select {
	-webkit-box-sizing: border-box;
	box-sizing: border-box;
	border: 1px solid #ddd;
	padding: 0 .75em;
	height: 2.507em;
	font-size: .97em;
	border-radius: 0;
	max-width: 100%;
	width: 100%;
	vertical-align: middle;
	background-color: #fff;
	color: #333;
	-webkit-box-shadow: inset 0 1px 2px rgba(0, 0, 0, .1);
	box-shadow: inset 0 1px 2px rgba(0, 0, 0, .1)
}

input[type=search], input[type=text] {
	-webkit-appearance: none;
	-moz-appearance: none;
	appearance: none
}

label {
	font-weight: 700;
	display: block;
	font-size: .9em;
	margin-bottom: .4em
}

input[type=checkbox] {
	display: inline;
	margin-right: 10px;
	font-size: 16px
}

select {
	-webkit-box-shadow: inset 0 -1.4em 1em 0 rgba(0, 0, 0, .02);
	box-shadow: inset 0 -1.4em 1em 0 rgba(0, 0, 0, .02);
	background-color: #fff;
	-webkit-appearance: none;
	-moz-appearance: none;
	background-image:
		url("data:image/svg+xml;charset=utf8, %3Csvg xmlns='http://www.w3.org/2000/svg' width='24' height='24' viewBox='0 0 24 24' fill='none' stroke='%23333' stroke-width='2' stroke-linecap='round' stroke-linejoin='round' class='feather feather-chevron-down'%3E%3Cpolyline points='6 9 12 15 18 9'%3E%3C/polyline%3E%3C/svg%3E");
	background-position: right .45em top 50%;
	background-repeat: no-repeat;
	padding-right: 1.4em;
	background-size: auto 16px;
	border-radius: 0;
	display: block
}

select.resize-select {
	width: 55px
}

@media screen and (-ms-high-contrast: active) , ( -ms-high-contrast :
	none) {
	select::-ms-expand {
		display: none
	}
}

i[class^=icon-] {
	font-family: 'fl-icons' !important;
	font-display: block;
	speak: none !important;
	margin: 0;
	padding: 0;
	display: inline-block;
	font-style: normal !important;
	font-weight: 400 !important;
	font-variant: normal !important;
	text-transform: none !important;
	position: relative;
	line-height: 1.2
}

button i, .button i {
	vertical-align: middle;
	top: -1.5px
}

.button.icon {
	margin-left: .12em;
	margin-right: .12em;
	min-width: 2.5em;
	padding-left: .6em;
	padding-right: .6em;
	display: inline-block
}

.button.icon i {
	font-size: 1.2em
}

.button.icon.is-small {
	border-width: 1px
}

.button.icon.is-small i {
	top: -1px
}

.nav>li>a>i {
	vertical-align: middle;
	font-size: 20px
}

.nav>li>a>i+span {
	margin-left: 5px
}

.has-dropdown .icon-angle-down {
	font-size: 16px;
	margin-left: .2em;
	opacity: .6
}

[data-icon-label] {
	position: relative
}

[data-icon-label="0"]:after {
	display: none
}

[data-icon-label]:after {
	content: attr(data-icon-label);
	position: absolute;
	font-style: normal;
	font-family: Arial, Sans-serif !important;
	top: -10px;
	right: -10px;
	font-weight: bolder;
	background-color: #d26e4b;
	-webkit-box-shadow: 1px 1px 3px 0px rgba(0, 0, 0, .3);
	box-shadow: 1px 1px 3px 0px rgba(0, 0, 0, .3);
	font-size: 11px;
	padding-left: 2px;
	padding-right: 2px;
	opacity: .9;
	line-height: 17px;
	letter-spacing: -.5px;
	height: 17px;
	min-width: 17px;
	border-radius: 99px;
	color: #fff;
	text-align: center;
	z-index: 1
}

.button [data-icon-label]:after {
	top: -12px;
	right: -12px
}

img {
	opacity: 1
}

.lightbox-content {
	background-color: #fff;
	max-width: 875px;
	margin: 0 auto;
	-webkit-transform: translateZ(0);
	transform: translateZ(0);
	-webkit-box-shadow: 3px 3px 20px 0 rgba(0, 0, 0, .15);
	box-shadow: 3px 3px 20px 0 rgba(0, 0, 0, .15);
	position: relative
}

.lightbox-content .lightbox-inner {
	padding: 30px 20px
}

.mfp-hide {
	display: none !important
}

label {
	color: #222
}

a {
	color: #334862;
	text-decoration: none
}

a.plain {
	color: currentColor
}

ul {
	list-style: disc
}

ul {
	margin-top: 0;
	padding: 0
}

ul ul {
	margin: 1.5em 0 1.5em 3em
}

li {
	margin-bottom: .6em
}

.button, button, input, select {
	margin-bottom: 1em
}

form, p, ul {
	margin-bottom: 1.3em
}

form p {
	margin-bottom: .5em
}

body {
	line-height: 1.6
}

h1, h2, h3, h4, h6 {
	color: #555;
	width: 100%;
	margin-top: 0;
	margin-bottom: .5em;
	text-rendering: optimizeSpeed
}

h1 {
	font-size: 1.7em;
	line-height: 1.3
}

h2 {
	font-size: 1.6em;
	line-height: 1.3
}

h3 {
	font-size: 1.25em
}

h4 {
	font-size: 1.125em
}

h6 {
	font-size: .85em;
	opacity: .8
}

@media ( max-width : 549px) {
	h1 {
		font-size: 1.4em
	}
	h2 {
		font-size: 1.2em
	}
	h3 {
		font-size: 1em
	}
}

p {
	margin-top: 0
}

h1>span {
	-webkit-box-decoration-break: clone;
	box-decoration-break: clone
}

.uppercase, h6, span.widget-title {
	line-height: 1.05;
	letter-spacing: .05em;
	text-transform: uppercase
}

span.widget-title {
	font-size: 1em;
	font-weight: 600
}

.is-normal {
	font-weight: 400
}

.uppercase {
	line-height: 1.2;
	text-transform: uppercase
}

.is-large {
	font-size: 1.15em
}

.is-small, .is-small.button {
	font-size: .8em
}

.is-smaller {
	font-size: .75em
}

.is-xsmall {
	font-size: .7em
}

@media ( max-width : 549px) {
	.is-large {
		font-size: 1em
	}
}

.nav>li>a {
	font-size: .8em
}

.nav>li.html {
	font-size: .85em
}

.nav-size-xlarge>li>a {
	font-size: 1.1em
}

.nav-spacing-xlarge>li {
	margin: 0 13px
}

.container:after, .row:after, .clearfix:after {
	content: "";
	display: table;
	clear: both
}

@media ( min-width : 850px) {
	.show-for-medium {
		display: none !important
	}
}

@media ( max-width : 849px) {
	.hide-for-medium {
		display: none !important
	}
}

.full-width {
	width: 100% !important;
	max-width: 100% !important;
	padding-left: 0 !important;
	padding-right: 0 !important;
	display: block
}

.mb-0 {
	margin-bottom: 0 !important
}

.ml-0 {
	margin-left: 0 !important
}

.inner-padding {
	padding: 30px
}

.text-left {
	text-align: left
}

.text-center {
	text-align: center
}

.text-center>div, .text-center .is-divider {
	margin-left: auto;
	margin-right: auto
}

.text-left .is-divider {
	margin-right: auto;
	margin-left: 0
}

.relative {
	position: relative !important
}

.absolute {
	position: absolute !important
}

.fixed {
	position: fixed !important;
	z-index: 12
}

.top {
	top: 0
}

.left {
	left: 0
}

.bottom {
	bottom: 0
}

.fill {
	position: absolute;
	top: 0;
	left: 0;
	height: 100%;
	right: 0;
	bottom: 0;
	padding: 0 !important;
	margin: 0 !important
}

.round {
	border-radius: 5px
}

.z-1 {
	z-index: 21
}

.z-top {
	z-index: 9995
}

.no-scrollbar {
	-ms-overflow-style: -ms-autohiding-scrollbar;
	scrollbar-width: none
}

.no-scrollbar::-webkit-scrollbar {
	width: 0 !important;
	height: 0 !important
}

.screen-reader-text {
	clip: rect(1px, 1px, 1px, 1px);
	position: absolute !important;
	height: 1px;
	width: 1px;
	overflow: hidden
}

.nav-anim>li {
	-webkit-transform: translateY(-15px);
	-ms-transform: translateY(-15px);
	transform: translateY(-15px);
	opacity: 0
}

.box-shadow-2 {
	-webkit-box-shadow: 0 3px 6px -4px rgba(0, 0, 0, .16), 0 3px 6px
		rgba(0, 0, 0, .23);
	box-shadow: 0 3px 6px -4px rgba(0, 0, 0, .16), 0 3px 6px
		rgba(0, 0, 0, .23)
}

.button.tooltip {
	opacity: 1
}

.nav-dark .nav>li>a {
	color: rgba(255, 255, 255, .8)
}

.nav-dark .nav-divided>li+li>a:after {
	border-color: rgba(255, 255, 255, .2)
}

.nav-dark .nav>li.html {
	color: #fff
}

html {
	overflow-x: hidden
}

@media ( max-width : 849px) {
	body {
		overflow-x: hidden
	}
}

#wrapper, #main {
	background-color: #fff;
	position: relative
}

.header, .header-wrapper {
	width: 100%;
	z-index: 30;
	position: relative;
	background-size: cover;
	background-position: 50% 0
}

.header-bg-color {
	background-color: rgba(255, 255, 255, .9)
}

.header-top, .header-bottom {
	display: -webkit-box;
	display: -ms-flexbox;
	display: flex;
	-webkit-box-align: center;
	-ms-flex-align: center;
	align-items: center;
	-ms-flex-wrap: no-wrap;
	flex-wrap: no-wrap
}

.header-bg-image, .header-bg-color {
	background-position: 50% 0
}

.header-top {
	background-color: #446084;
	z-index: 11;
	position: relative;
	min-height: 20px
}

.header-main {
	z-index: 10;
	position: relative
}

.header-bottom {
	z-index: 9;
	position: relative;
	min-height: 35px
}

.top-divider {
	margin-bottom: -1px;
	border-top: 1px solid currentColor;
	opacity: .1
}

.nav>li.header-divider {
	border-left: 1px solid rgba(0, 0, 0, .1);
	height: 30px;
	vertical-align: middle;
	position: relative;
	margin: 0 7.5px
}

.post {
	margin: 0 0 30px
}

.entry-header-text {
	padding: 1.5em 0 1.5em
}

.entry-content {
	padding-top: 1.5em;
	padding-bottom: 1.5em
}

.article-inner.has-shadow {
	background-color: #fff
}

.article-inner.has-shadow .entry-content, .article-inner.has-shadow .entry-header-text
	{
	padding-left: 1.5em;
	padding-right: 1.5em
}

.badge.post-date {
	top: 7%
}

.entry-image-float {
	position: relative
}

@media ( min-width : 850px) {
	.entry-image-float {
		max-width: 50%;
		float: left;
		margin-right: 2em
	}
	.entry-image-float+.entry-content {
		padding-top: 0
	}
}

.post .entry-summary p:last-of-type {
	margin-bottom: 0
}

.more-link {
	margin-top: 1.5em
}

.updated:not(.published) {
	display: none
}

.widget {
	margin-bottom: 1.5em
}

.widget ul {
	margin: 0
}

.widget li {
	list-style: none
}

.widget>ul>li {
	list-style: none;
	margin-bottom: .3em;
	text-align: left;
	margin: 0
}

.widget>ul>li>a {
	display: inline-block;
	padding: 6px 0;
	-webkit-box-flex: 1;
	-ms-flex: 1;
	flex: 1
}

.widget>ul>li:before {
	font-family: 'fl-icons';
	display: inline-block;
	opacity: .6;
	margin-right: 6px
}

.widget>ul>li+li {
	border-top: 1px solid #ececec
}

html {
	background-color: #5b5b5b
}

.back-to-top {
	margin: 0;
	opacity: 0;
	bottom: 20px;
	right: 20px;
	-webkit-transform: translateY(30%);
	-ms-transform: translateY(30%);
	transform: translateY(30%)
}

.back-to-top.left {
	left: 20px;
	right: unset
}

.logo {
	line-height: 1;
	margin: 0
}

.logo a {
	text-decoration: none;
	display: block;
	color: #446084;
	font-size: 32px;
	text-transform: uppercase;
	font-weight: bolder;
	margin: 0
}

.logo img {
	display: block;
	width: auto
}

.header-logo-dark {
	display: none !important
}

.logo-left .logo {
	margin-left: 0;
	margin-right: 30px
}

@media screen and (max-width: 849px) {
	.header-inner .nav {
		-ms-flex-wrap: nowrap;
		flex-wrap: nowrap
	}
	.medium-logo-center .flex-left {
		-webkit-box-ordinal-group: 2;
		-ms-flex-order: 1;
		order: 1;
		-webkit-box-flex: 1;
		-ms-flex: 1 1 0px;
		flex: 1 1 0
	}
	.medium-logo-center .logo {
		-webkit-box-ordinal-group: 3;
		-ms-flex-order: 2;
		order: 2;
		text-align: center;
		margin: 0 15px
	}
	.medium-logo-center .logo img {
		margin: 0 auto
	}
	.medium-logo-center .flex-right {
		-webkit-box-flex: 1;
		-ms-flex: 1 1 0px;
		flex: 1 1 0;
		-webkit-box-ordinal-group: 4;
		-ms-flex-order: 3;
		order: 3
	}
}

.page-title {
	position: relative
}

.searchform-wrapper form {
	margin-bottom: 0
}

.mobile-nav>.search-form {
	padding: 5px 0;
	width: 100%
}

.widget_search .submit-button, .searchform-wrapper:not(.form-flat) .submit-button
	{
	border-top-left-radius: 0 !important;
	border-bottom-left-radius: 0 !important
}

.searchform {
	position: relative
}

.searchform .button.icon {
	margin: 0
}

.searchform .button.icon i {
	font-size: 1.2em
}

.searchform-wrapper {
	width: 100%
}

.col .live-search-results, .header .search-form .live-search-results {
	text-align: left;
	color: #111;
	top: 105%;
	-webkit-box-shadow: 0 0 10px 0 rgba(0, 0, 0, .1);
	box-shadow: 0 0 10px 0 rgba(0, 0, 0, .1);
	left: 0;
	right: 0;
	background-color: rgba(255, 255, 255, .95);
	position: absolute
}

.icon-phone:before {
	content: "\e600"
}

.icon-menu:before {
	content: "\e800"
}

.icon-shopping-basket:before {
	content: "\e909"
}

.icon-angle-up:before {
	content: "\f106"
}

.icon-angle-down:before {
	content: "\f107"
}

.icon-twitter:before {
	content: "\e001"
}

.icon-envelop:before {
	content: "\e003"
}

.icon-facebook:before {
	content: "\e002"
}

.icon-instagram:before {
	content: "\e00e"
}

.icon-pinterest:before {
	content: "\e010"
}

.icon-search:before {
	content: "\e012"
}

.icon-linkedin:before {
	content: "\e016"
}

.text-center .social-icons {
	margin-left: auto;
	margin-right: auto
}

.social-icons {
	display: inline-block;
	vertical-align: middle;
	font-size: .85em;
	color: #999
}

.html .social-icons {
	font-size: 1em
}

.html .social-icons .button {
	margin-bottom: 0
}

.social-icons i {
	min-width: 1em
}

.star-rating {
	text-align: left;
	font-size: 16px;
	display: block;
	overflow: hidden;
	position: relative;
	height: 1em;
	line-height: 1em;
	letter-spacing: 0;
	margin: .5em 0;
	width: 5.06em;
	font-family: "fl-icons" !important;
	font-weight: 400 !important;
	-webkit-font-smoothing: antialiased;
	-moz-osx-font-smoothing: grayscale
}

.star-rating:before {
	content: '\e006\e006\e006\e006\e006';
	color: #d26e4b;
	float: left;
	top: 0;
	left: 0;
	position: absolute
}

.star-rating span {
	overflow: hidden;
	float: left;
	width: 10px;
	height: 10px;
	top: 0;
	left: 0;
	font-family: "fl-icons" !important;
	font-weight: 400 !important;
	position: absolute;
	padding-top: 1.5em
}

.star-rating span:before {
	content: '\e005\e005\e005\e005\e005';
	color: #d26e4b;
	top: 0;
	position: absolute;
	left: 0
}

.woocommerce-form-login .button {
	margin-bottom: 0
}

p.form-row-wide {
	clear: both
}

span.amount {
	white-space: nowrap;
	color: #111;
	font-weight: 700
}

.header-cart-title span.amount {
	color: currentColor
}

ul.product_list_widget li {
	list-style: none;
	padding: 10px 0 5px 75px;
	min-height: 80px;
	position: relative;
	overflow: hidden;
	vertical-align: top;
	line-height: 1.33
}

ul.product_list_widget li+li {
	border-top: 1px solid #ececec
}

ul.product_list_widget li a:not(.remove) {
	display: block;
	margin-bottom: 5px;
	padding: 0;
	overflow: hidden;
	-o-text-overflow: ellipsis;
	text-overflow: ellipsis;
	line-height: 1.3
}

ul.product_list_widget li img {
	top: 10px;
	position: absolute;
	left: 0;
	width: 60px;
	height: 60px;
	margin-bottom: 5px;
	-o-object-fit: cover;
	object-fit: cover;
	-o-object-position: 50% 50%;
	object-position: 50% 50%
}

.woocommerce-mini-cart__empty-message {
	text-align: center
}

:root { -
	-primary-color: #377801
}

.header-main {
	height: 89px
}

#logo img {
	max-height: 89px
}

#logo {
	width: 168px
}

#logo img {
	padding: 3px 0
}

.header-bottom {
	min-height: 39px
}

.header-top {
	min-height: 20px
}

.search-form {
	width: 100%
}

.header-bg-color, .header-wrapper {
	background-color: rgba(255, 250, 196, .74)
}

.header-bottom {
	background-color: rgba(79, 7, 14, .9)
}

.header-main .nav>li>a {
	line-height: 29px
}

@media ( max-width : 549px) {
	.header-main {
		height: 70px
	}
	#logo img {
		max-height: 70px
	}
}

.nav-dropdown-has-arrow.nav-dropdown-has-border li.has-dropdown:before {
	border-bottom-color: #357f13
}

.nav .nav-dropdown {
	border-color: #357f13
}

.nav-dropdown {
	border-radius: 10px
}

.nav-dropdown {
	font-size: 112%
}

.nav-dropdown-has-arrow li.has-dropdown:after {
	border-bottom-color: rgba(245, 255, 183, .95)
}

.nav .nav-dropdown {
	background-color: rgba(245, 255, 183, .95)
}

.header-top {
	background-color: #68182d !important
}

.blog-wrapper {
	background-color: rgba(255, 249, 206, .5)
}

.logo a, .badge-outline .badge-inner, .is-outline.primary {
	color: #377801
}

button[type=submit], .button.submit-button, .button.primary:not(.is-outline),
	.nav-line-grow>li>a:before, .header-top, .button.primary:not(.is-outline),
	.badge-inner {
	background-color: #377801
}

body {
	color: #383838
}

.nav>li>a {
	font-family: "Roboto Condensed", sans-serif
}

.nav>li>a {
	font-weight: 700
}

h1, h2, h3, h4, h6 {
	font-family: "Roboto Condensed", sans-serif
}

h1, h2, h3, h4, h6 {
	font-weight: 0
}

h1, h2, h3, h4, h6 {
	color: #7d0c0c
}

.header:not(.transparent) .header-nav-main.nav>li>a {
	color: #aa0404
}

.header-nav-main.nav-line-grow>li>a:before {
	color: #FFF !important;
	background-color: #397904
}

a {
	color: #9e0a0a
}

.widget a {
	color: #444
}

.is-divider {
	background-color: #1e73be
}

[data-icon-label]:after {
	background-color: rgba(190, 2, 2, .9) !important
}

.star-rating span:before, .star-rating:before {
	color: #e78c03
}

html {
	background-color: #aa0404
}
</style>

<main id="main" class="">
	<div id="content" class="blog-wrapper blog-archive page-wrapper">
		<header class="archive-page-header">
			<div class="row">
				<div class="large-12 text-center col">
					<h1 class="page-title is-large uppercase" style="font-size: 1.9em">
						Năm: <span>2020</span>
					</h1>
				</div>
			</div>
		</header>
		<div class="row row-large row-divided ">
			<div class="large-9 col">
				<div id="post-list">
					<c:forEach var="item" items="${model.listResult}">
						<article id="post-8784"
							class="post-8784 post type-post status-publish format-standard has-post-thumbnail hentry category-nguyen-lieu-thao-moc tag-hoang-dan">

							<div
								class="article-inner has-shadow box-shadow-2 box-shadow-3-hover">
								<header class="entry-header">
									<div class="entry-header-text text-left">
										<h6 class="entry-category is-xsmall">
											<a href="" rel="category tag"
												style="font-size: 2.0em; font-weight: 700;">Nguyên liệu
												thảo mộc</a>
										</h6>
										<h2 class="entry-title">
											<a href="" rel="bookmark" class="plain">${item.title}</a>
										</h2>
										<div class="entry-divider is-divider small"></div>
										<div class="entry-meta uppercase is-xsmall"
											style="font-size: 1.0em">
											<span class="posted-on">Đăng ngày <a href=""
												rel="bookmark"><time class="entry-date published"
														datetime="2019-12-08T01:51:03+07:00">08/12/2020</time> <time
														class="updated" datetime="2019-12-11T02:07:16+07:00">11/12/2019</time></a></span><span
												class="byline"> bởi <span class="meta-author vcard"><a
													class="url fn n" href=""> Hương Bài Lâm Hùng</a></span></span>
										</div>
									</div>
								</header>
								<div class="entry-image-float">
									<a href=""> <img width="1020" height="713"
										src="${item.thumbnail }"
										class="attachment-large size-large wp-post-image"
										alt="Hoàng Đàn nguyên liệu quý có trong hương nhang hảo hạng"
										loading="lazy" srcset=""
										sizes="(max-width: 1020px) 100vw, 1020px">
									</a>
									<div class="badge absolute top post-date badge-outline">
										<div class="badge-inner">
											<span class="post-date-day">08</span><br> <span
												class="post-date-month is-small">Th12</span>
										</div>
									</div>
								</div>
								<div class="entry-content">
									<div class="entry-summary">
										<p style="font-size: 1.0em; font-family: sans-serif">
											${item.shortdese}</p>
										<div class="text-left">
											<c:url var="updateNewURL" value="/web/chi-tiet-bai-viet">
												<c:param name="id" value="${item.id}" />
											</c:url>

											<a class="more-link button primary is-outline is-smaller"
												href="${updateNewURL}">Tiếp tục đọc <span
												class="meta-nav">→</span>
											</a>
										</div>
									</div>
								</div>
								<div class="clearfix"></div>
								<footer class="entry-meta clearfix">
									<span class="cat-links"> Được đăng trong <a href=""
										rel="category tag">${item.tenTheLoai}</a>
									</span><span class="sep">&nbsp;|&nbsp;</span> <span class="tags-links">
										Được gắn thẻ <a href="" rel="tag">hoàng đàn</a>
									</span> <span class="comments-link pull-right"><a href=""><strong>2</strong>
											Bình luận</a></span>
								</footer>
							</div>
						</article>
					</c:forEach>
				</div>

			</div>
			<div class="post-sidebar large-3 col">
				<div id="secondary" class="widget-area " role="complementary">
					<aside id="search-2" class="widget widget_search">
						<form method="get" class="searchform" action="" role="search">
							<div class="flex-row relative">
								<div class="flex-col flex-grow">
									<input type="search" class="search-field mb-0" name="s"
										value="" id="s"
										placeholder="Bạn đang cần loại hương nhang nào?"
										autocomplete="off">
								</div>
								<div class="flex-col">
									<button type="submit"
										class="ux-search-submit submit-button secondary button icon mb-0"
										aria-label="Submit">
										<i class="icon-search"></i>
									</button>
								</div>
							</div>
							<div class="live-search-results text-left z-top">
								<div class="autocomplete-suggestions"
									style="position: absolute; display: none; max-height: 300px; z-index: 9999;"></div>
							</div>
						</form>
					</aside>
					<aside id="woocommerce_products-3"
						class="widget woocommerce widget_products">
						<span class="widget-title "><span>Sản phẩm</span></span>
						<div class="is-divider small"></div>
						<ul class="product_list_widget">
							<li><a href=""> <img width="100" height="100" src=""
									class="attachment-woocommerce_gallery_thumbnail size-woocommerce_gallery_thumbnail"
									alt="sản phẩm hương nhang vòng 3 ngày" loading="lazy" srcset=""
									sizes="(max-width: 100px) 100vw, 100px"> <span
									class="product-title">Hương Nhang Vòng 3 Ngày</span>
							</a>
								<div class="star-rating" role="img"
									aria-label="Được xếp hạng 4.50 5 sao">
									<span style="width: 90%">Được xếp hạng <strong
										class="rating">4.50</strong> 5 sao
									</span>
								</div> <span class="woocommerce-Price-amount amount"><bdi>79.000<span
										class="woocommerce-Price-currencySymbol">₫</span></bdi></span></li>
							<li>
						</ul>
					</aside>
				</div>
			</div>
		</div>
	</div>
</main>