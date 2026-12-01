;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.authorizenet.sim

(ns AuthorizeNetSimData (:require-macros [JR]))

(JR/register 'AuthorizeNetSimData nil '[])

(def jsv_X_FP_HASH (atom nil))
(def jsv_X_FP_SEQUENCE (atom nil))
(def jsv_X_FP_TIMESTAMP (atom nil))
(def jsv_X_SHOW_FORM (atom nil))
(def jsv_X_HEADER_HTML_PAYMENT_FORM (atom nil))
(def jsv_X_FOOTER_HTML_PAYMENT_FORM (atom nil))
(def jsv_X_HEADER_HTML_RECEIPT (atom nil))
(def jsv_X_FOOTER_HTML_RECEIPT (atom nil))
(def jsv_X_RECEIPT_LINK_TEXT (atom nil))
(def jsv_X_RECEIPT_LINK_URL (atom nil))
(def jsv_X_LOGO_URL (atom nil))
(def jsv_X_BACKGROUND_URL (atom nil))
(def jsv_X_COLOR_BACKGROUND (atom nil))
(def jsv_X_COLOR_LINK (atom nil))
(def jsv_X_COLOR_TEXT (atom nil))
(def jsv_X_RELAY_URL (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_X_FP_HASH [] (JR/ensure-init jclinit-state jclinit) @jsv_X_FP_HASH)
(defn jstatic_set_X_FP_HASH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_FP_HASH v))
(defn jstatic_X_FP_SEQUENCE [] (JR/ensure-init jclinit-state jclinit) @jsv_X_FP_SEQUENCE)
(defn jstatic_set_X_FP_SEQUENCE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_FP_SEQUENCE v))
(defn jstatic_X_FP_TIMESTAMP [] (JR/ensure-init jclinit-state jclinit) @jsv_X_FP_TIMESTAMP)
(defn jstatic_set_X_FP_TIMESTAMP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_FP_TIMESTAMP v))
(defn jstatic_X_SHOW_FORM [] (JR/ensure-init jclinit-state jclinit) @jsv_X_SHOW_FORM)
(defn jstatic_set_X_SHOW_FORM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_SHOW_FORM v))
(defn jstatic_X_HEADER_HTML_PAYMENT_FORM [] (JR/ensure-init jclinit-state jclinit) @jsv_X_HEADER_HTML_PAYMENT_FORM)
(defn jstatic_set_X_HEADER_HTML_PAYMENT_FORM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_HEADER_HTML_PAYMENT_FORM v))
(defn jstatic_X_FOOTER_HTML_PAYMENT_FORM [] (JR/ensure-init jclinit-state jclinit) @jsv_X_FOOTER_HTML_PAYMENT_FORM)
(defn jstatic_set_X_FOOTER_HTML_PAYMENT_FORM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_FOOTER_HTML_PAYMENT_FORM v))
(defn jstatic_X_HEADER_HTML_RECEIPT [] (JR/ensure-init jclinit-state jclinit) @jsv_X_HEADER_HTML_RECEIPT)
(defn jstatic_set_X_HEADER_HTML_RECEIPT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_HEADER_HTML_RECEIPT v))
(defn jstatic_X_FOOTER_HTML_RECEIPT [] (JR/ensure-init jclinit-state jclinit) @jsv_X_FOOTER_HTML_RECEIPT)
(defn jstatic_set_X_FOOTER_HTML_RECEIPT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_FOOTER_HTML_RECEIPT v))
(defn jstatic_X_RECEIPT_LINK_TEXT [] (JR/ensure-init jclinit-state jclinit) @jsv_X_RECEIPT_LINK_TEXT)
(defn jstatic_set_X_RECEIPT_LINK_TEXT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_RECEIPT_LINK_TEXT v))
(defn jstatic_X_RECEIPT_LINK_URL [] (JR/ensure-init jclinit-state jclinit) @jsv_X_RECEIPT_LINK_URL)
(defn jstatic_set_X_RECEIPT_LINK_URL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_RECEIPT_LINK_URL v))
(defn jstatic_X_LOGO_URL [] (JR/ensure-init jclinit-state jclinit) @jsv_X_LOGO_URL)
(defn jstatic_set_X_LOGO_URL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_LOGO_URL v))
(defn jstatic_X_BACKGROUND_URL [] (JR/ensure-init jclinit-state jclinit) @jsv_X_BACKGROUND_URL)
(defn jstatic_set_X_BACKGROUND_URL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_BACKGROUND_URL v))
(defn jstatic_X_COLOR_BACKGROUND [] (JR/ensure-init jclinit-state jclinit) @jsv_X_COLOR_BACKGROUND)
(defn jstatic_set_X_COLOR_BACKGROUND [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_COLOR_BACKGROUND v))
(defn jstatic_X_COLOR_LINK [] (JR/ensure-init jclinit-state jclinit) @jsv_X_COLOR_LINK)
(defn jstatic_set_X_COLOR_LINK [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_COLOR_LINK v))
(defn jstatic_X_COLOR_TEXT [] (JR/ensure-init jclinit-state jclinit) @jsv_X_COLOR_TEXT)
(defn jstatic_set_X_COLOR_TEXT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_COLOR_TEXT v))
(defn jstatic_X_RELAY_URL [] (JR/ensure-init jclinit-state jclinit) @jsv_X_RELAY_URL)
(defn jstatic_set_X_RELAY_URL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_RELAY_URL v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_X_FP_HASH "x_fp_hash")
    (reset! jsv_X_FP_SEQUENCE "x_fp_sequence")
    (reset! jsv_X_FP_TIMESTAMP "x_fp_timestamp")
    (reset! jsv_X_SHOW_FORM "x_show_form")
    (reset! jsv_X_HEADER_HTML_PAYMENT_FORM "x_header_html_payment_form")
    (reset! jsv_X_FOOTER_HTML_PAYMENT_FORM "x_footer_html_payment_form")
    (reset! jsv_X_HEADER_HTML_RECEIPT "x_header_html_receipt")
    (reset! jsv_X_FOOTER_HTML_RECEIPT "x_footer_html_receipt")
    (reset! jsv_X_RECEIPT_LINK_TEXT "x_receipt_link_text")
    (reset! jsv_X_RECEIPT_LINK_URL "x_receipt_link_url")
    (reset! jsv_X_LOGO_URL "x_logo_url")
    (reset! jsv_X_BACKGROUND_URL "x_background_url")
    (reset! jsv_X_COLOR_BACKGROUND "x_color_background")
    (reset! jsv_X_COLOR_LINK "x_color_link")
    (reset! jsv_X_COLOR_TEXT "x_color_text")
    (reset! jsv_X_RELAY_URL "x_relay_url")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AuthorizeNetSimData)] (jinit_0 o) o))



