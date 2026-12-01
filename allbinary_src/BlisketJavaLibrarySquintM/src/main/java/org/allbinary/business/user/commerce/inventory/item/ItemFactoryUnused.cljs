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
;; package org.allbinary.business.user.commerce.inventory.item

(ns ItemFactoryUnused (:require-macros [JR]))

(JR/register 'ItemFactoryUnused nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'ItemFactoryUnused)] (jinit_0 o) o))

    
(defn jm_getInstance_1_oLjava_util_HashMap_ [p_hashMap]
  (let [this nil l_hashMap (volatile! p_hashMap)]
        (Item/jnew_1 @l_hashMap)))

(declare jm_getInstance_1_oLjava_util_HashMap_ jm_getInstance_1_oLjavax_servlet_http_HttpServletRequest_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Ljava/util/HashMap;" jm_getInstance_1_oLjava_util_HashMap_]["Ljavax/servlet/http/HttpServletRequest;" jm_getInstance_1_oLjavax_servlet_http_HttpServletRequest_]] jargs jargs))

    
(defn jm_getInstance_1_oLjavax_servlet_http_HttpServletRequest_ [p_request]
  (let [this nil l_request (volatile! p_request)]
        (Item/jnew_1 (JR/invoke (RequestParams/jnew_1 @l_request) :jm_toHashMap_0))))



