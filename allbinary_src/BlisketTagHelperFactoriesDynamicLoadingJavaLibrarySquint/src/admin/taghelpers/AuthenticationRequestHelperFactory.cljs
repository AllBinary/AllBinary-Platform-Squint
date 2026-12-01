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
;; package admin.taghelpers

(ns AuthenticationRequestHelperFactory (:require-macros [JR]))

(JR/register 'AuthenticationRequestHelperFactory nil '[TagHelperFactoryInterface])

(def jsv_CLASSNAME (atom nil))
(def jsv_FACTORYNAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASSNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASSNAME)
(defn jstatic_set_CLASSNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASSNAME v))
(defn jstatic_FACTORYNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FACTORYNAME)
(defn jstatic_set_FACTORYNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FACTORYNAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASSNAME "admin.taghelpers.AuthenticationRequestHelper")
    (reset! jsv_FACTORYNAME "AuthenticationRequestHelperFactory")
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
  (let [o (JR/alloc 'AuthenticationRequestHelperFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
        (JR/scall 'HelperFactory :jm_getInstance_4 (AuthenticationRequestHelperFactory/jstatic_FACTORYNAME) (AuthenticationRequestHelperFactory/jstatic_CLASSNAME) @l_hashMap @l_pageContext)))
(JR/signature 'AuthenticationRequestHelperFactory :jm_getInstance_2 "Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_)

(declare jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_)
(defn jm_getInstance_2 [& jargs]
  (JR/overload "jm_getInstance_2" [["Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_]["Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_]] (rest jargs) jargs))

    
(defn jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_ [this p_hashMap p_httpServletRequest]
  (let [ l_hashMap (volatile! p_hashMap) l_httpServletRequest (volatile! p_httpServletRequest)]
        (JR/scall 'HelperFactory :jm_getInstance_4 (AuthenticationRequestHelperFactory/jstatic_FACTORYNAME) (AuthenticationRequestHelperFactory/jstatic_CLASSNAME) @l_hashMap @l_httpServletRequest)))
(JR/signature 'AuthenticationRequestHelperFactory :jm_getInstance_2 "Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" 'jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_)



