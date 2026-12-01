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
;; package org.allbinary.business.user.commerce.money.payment

(ns PaymentData (:require-macros [JR]))

(JR/register 'PaymentData nil '[])

(def jsv_MIN (atom 0))
(def jsv_MAX (atom 0))
(def jsv_ADDNEW (atom nil))
(def jsv_VIEW (atom nil))
(def jsv_SELECT (atom nil))
(def jsv_CHANGE (atom nil))
(def jsv_PAYMENT (atom nil))
(def jsv_METHOD (atom nil))
(def jsv_ID (atom nil))
(def jsv_NUMBER (atom nil))
(def jsv_NAME (atom nil))
(def jsv_TYPE (atom nil))
(def jsv_EXPIRATION (atom nil))
(def jsv_TENDERTYPE (atom nil))
(def jsv_TRANSACTIONTYPE (atom nil))
(def jsv_ABA (atom nil))
(def jsv_ACCOUNT (atom nil))
(def jsv_ACCOUNTTYPE (atom nil))
(def jsv_AUTHORIZATIONCODE (atom nil))
(def jsv_CHECKNUMBER (atom nil))
(def jsv_CHECKTYPE (atom nil))
(def jsv_DRIVERSLICENSE (atom nil))
(def jsv_MAGNETICINKCHECKREADER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MIN [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN)
(defn jstatic_set_MIN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN v))
(defn jstatic_MAX [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX)
(defn jstatic_set_MAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX v))
(defn jstatic_ADDNEW [] (JR/ensure-init jclinit-state jclinit) @jsv_ADDNEW)
(defn jstatic_set_ADDNEW [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADDNEW v))
(defn jstatic_VIEW [] (JR/ensure-init jclinit-state jclinit) @jsv_VIEW)
(defn jstatic_set_VIEW [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VIEW v))
(defn jstatic_SELECT [] (JR/ensure-init jclinit-state jclinit) @jsv_SELECT)
(defn jstatic_set_SELECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SELECT v))
(defn jstatic_CHANGE [] (JR/ensure-init jclinit-state jclinit) @jsv_CHANGE)
(defn jstatic_set_CHANGE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CHANGE v))
(defn jstatic_PAYMENT [] (JR/ensure-init jclinit-state jclinit) @jsv_PAYMENT)
(defn jstatic_set_PAYMENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PAYMENT v))
(defn jstatic_METHOD [] (JR/ensure-init jclinit-state jclinit) @jsv_METHOD)
(defn jstatic_set_METHOD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_METHOD v))
(defn jstatic_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_ID)
(defn jstatic_set_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ID v))
(defn jstatic_NUMBER [] (JR/ensure-init jclinit-state jclinit) @jsv_NUMBER)
(defn jstatic_set_NUMBER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NUMBER v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE)
(defn jstatic_set_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE v))
(defn jstatic_EXPIRATION [] (JR/ensure-init jclinit-state jclinit) @jsv_EXPIRATION)
(defn jstatic_set_EXPIRATION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_EXPIRATION v))
(defn jstatic_TENDERTYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TENDERTYPE)
(defn jstatic_set_TENDERTYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TENDERTYPE v))
(defn jstatic_TRANSACTIONTYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TRANSACTIONTYPE)
(defn jstatic_set_TRANSACTIONTYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TRANSACTIONTYPE v))
(defn jstatic_ABA [] (JR/ensure-init jclinit-state jclinit) @jsv_ABA)
(defn jstatic_set_ABA [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ABA v))
(defn jstatic_ACCOUNT [] (JR/ensure-init jclinit-state jclinit) @jsv_ACCOUNT)
(defn jstatic_set_ACCOUNT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ACCOUNT v))
(defn jstatic_ACCOUNTTYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_ACCOUNTTYPE)
(defn jstatic_set_ACCOUNTTYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ACCOUNTTYPE v))
(defn jstatic_AUTHORIZATIONCODE [] (JR/ensure-init jclinit-state jclinit) @jsv_AUTHORIZATIONCODE)
(defn jstatic_set_AUTHORIZATIONCODE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_AUTHORIZATIONCODE v))
(defn jstatic_CHECKNUMBER [] (JR/ensure-init jclinit-state jclinit) @jsv_CHECKNUMBER)
(defn jstatic_set_CHECKNUMBER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CHECKNUMBER v))
(defn jstatic_CHECKTYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_CHECKTYPE)
(defn jstatic_set_CHECKTYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CHECKTYPE v))
(defn jstatic_DRIVERSLICENSE [] (JR/ensure-init jclinit-state jclinit) @jsv_DRIVERSLICENSE)
(defn jstatic_set_DRIVERSLICENSE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DRIVERSLICENSE v))
(defn jstatic_MAGNETICINKCHECKREADER [] (JR/ensure-init jclinit-state jclinit) @jsv_MAGNETICINKCHECKREADER)
(defn jstatic_set_MAGNETICINKCHECKREADER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAGNETICINKCHECKREADER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MIN 4)
    (reset! jsv_MAX 19)
    (reset! jsv_ADDNEW "Add New Payment")
    (reset! jsv_VIEW "View Payment")
    (reset! jsv_SELECT "Select Payment")
    (reset! jsv_CHANGE "Change Payment")
    (reset! jsv_PAYMENT "PAYMENT")
    (reset! jsv_METHOD "PAYMENT_METHOD")
    (reset! jsv_ID "PAYMENT_ID")
    (reset! jsv_NUMBER "PAYMENT_NUMBER")
    (reset! jsv_NAME "PAYMENT_NAME")
    (reset! jsv_TYPE "PAYMENT_TYPE")
    (reset! jsv_EXPIRATION "PAYMENT_EXPIRATION")
    (reset! jsv_TENDERTYPE "PAYMENT_TENDERTYPE")
    (reset! jsv_TRANSACTIONTYPE "PAYMENT_TRANSACTIONTYPE")
    (reset! jsv_ABA "PAYMENT_ABA")
    (reset! jsv_ACCOUNT "PAYMENT_ACCOUNT")
    (reset! jsv_ACCOUNTTYPE "PAYMENT_ACCOUNTTYPE")
    (reset! jsv_AUTHORIZATIONCODE "PAYMENT_AUTHORIZATIONCODE")
    (reset! jsv_CHECKNUMBER "PAYMENT_CHECKNUMBER")
    (reset! jsv_CHECKTYPE "PAYMENT_CHECKTYPE")
    (reset! jsv_DRIVERSLICENSE "PAYMENT_DRIVERSLICENSE")
    (reset! jsv_MAGNETICINKCHECKREADER "PAYMENT_MAGNETICINKCHECKREADER")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentData)] (jinit_0 o) o))



