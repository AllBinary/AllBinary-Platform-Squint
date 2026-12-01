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
;; package org.allbinary.logic.control.workflow

(ns RequestWorkFlowFactory (:require-macros [JR]))

(JR/register 'RequestWorkFlowFactory nil '[])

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
  (let [o (JR/alloc 'RequestWorkFlowFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_4 [p_request p_response p_servletConfig p_servletContext]
  (let [this nil l_request (volatile! p_request) l_response (volatile! p_response) l_servletConfig (volatile! p_servletConfig) l_servletContext (volatile! p_servletContext) l_httpRequest (volatile! nil) l_requestCommand (volatile! nil) l_index (volatile! nil) l_storeName (volatile! nil) l_requestName (volatile! nil)]
        (vreset! l_httpRequest @l_request)
        (vreset! l_requestCommand (JR/invoke @l_httpRequest :jm_getPathInfo_0))
        (vreset! l_index (JR/invoke @l_requestCommand :jm_indexOf_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)))
        (vreset! l_storeName (JR/invoke @l_requestCommand :jm_substring_2 0 @l_index))
        (vreset! l_requestName (JR/invoke @l_requestCommand :jm_substring_2 @l_index (JR/slength @l_requestCommand)))
        (JR/invoke (JR/invoke (JR/scall 'WorkFlowEntityFactory :jm_getInstance_0) :jm_create2_0) :jm_get_2 @l_requestName @l_storeName)))

    
(defn jm_getInstance_2 [p_hashMap p_pageContext]
  (let [this nil l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_workFlowName (volatile! nil) l_weblisketSession (volatile! nil) l_storeName (volatile! nil)]
        (vreset! l_workFlowName (JR/invoke (JR/invoke @l_pageContext :jm_getRequest_0) :jm_getParameter_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME)))
        (vreset! l_weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
        (vreset! l_storeName (JR/invoke @l_weblisketSession :jm_getStoreName_0))
        (JR/invoke (JR/invoke (JR/scall 'WorkFlowEntityFactory :jm_getInstance_0) :jm_create2_0) :jm_get_2 @l_workFlowName @l_storeName)))



