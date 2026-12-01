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
;; package org.allbinary.business.user

(ns NewUserFactory (:require-macros [JR]))

(JR/register 'NewUserFactory nil '[])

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
  (let [o (JR/alloc 'NewUserFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (User/jnew_0)))

    
(defn jm_getInstance_1 [p_transformInfoInterface]
  (let [this nil l_transformInfoInterface (volatile! p_transformInfoInterface) l_httpTransformInfoInterface (volatile! nil) l_httpServletRequest (volatile! nil) l_hashMap (volatile! nil) l_role (volatile! nil)]
        (vreset! l_httpTransformInfoInterface @l_transformInfoInterface)
        (vreset! l_httpServletRequest (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0) :jm_getRequest_0))
        (vreset! l_hashMap (JR/invoke (RequestParams/jnew_1 @l_httpServletRequest) :jm_toHashMap_0))
        (vreset! l_role (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_get_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME"))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserRoleData "NAME")) @l_role)
        (JR/scall 'CreateUserFactory :jm_getInstance_1 @l_hashMap)))

    
(defn jm_getInstance_2 [p_httpServletRequest p_propertiesHashMap]
  (let [this nil l_httpServletRequest (volatile! p_httpServletRequest) l_propertiesHashMap (volatile! p_propertiesHashMap) l_requestHashMap (volatile! nil) l_roleString (volatile! nil)]
        (if (some? @l_propertiesHashMap)
            (do
            (vreset! l_requestHashMap (JR/invoke (RequestParams/jnew_1 @l_httpServletRequest) :jm_toHashMap_0))
            (vreset! l_roleString (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME"))))
            (JR/invoke @l_requestHashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserRoleData "NAME")) @l_roleString)
            (JR/scall 'CreateUserFactory :jm_getInstance_1 @l_requestHashMap))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Null HashMap"))))))



