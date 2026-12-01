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

(JR/register 'AuthenticationRequestHelperFactory 'TagHelperFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (TagHelperFactory/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AuthenticationRequestHelperFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (AuthenticationRequestHelper/jnew_2 @l_hashMap @l_pageContext)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AuthenticationRequestHelperFactory :jm_getInstance_2 "Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_)

(declare jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_)
(defn jm_getInstance_2 [& jargs]
  (JR/overload "jm_getInstance_2" [["Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_]["Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_]] (rest jargs) jargs))

    
(defn jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_ [this p_hashMap p_httpServletRequest]
  (let [ l_hashMap (volatile! p_hashMap) l_httpServletRequest (volatile! p_httpServletRequest) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (AuthenticationRequestHelper/jnew_2 @l_hashMap @l_httpServletRequest)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AuthenticationRequestHelperFactory :jm_getInstance_2 "Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" 'jm_getInstance_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_)



