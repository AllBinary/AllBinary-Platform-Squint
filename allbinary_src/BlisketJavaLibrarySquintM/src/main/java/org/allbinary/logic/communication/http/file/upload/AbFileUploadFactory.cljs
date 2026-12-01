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
;; package org.allbinary.logic.communication.http.file.upload

(ns AbFileUploadFactory (:require-macros [JR]))

(JR/register 'AbFileUploadFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbFileUploadFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbFileUploadFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbFileUploadFactory)] (jinit_0 o) o))

    
(defn jm_getFileItemStreamList_1 [this p_httpServletRequest]
  (let [ l_httpServletRequest (volatile! p_httpServletRequest) l_fileUpload (volatile! nil) l_iterator (volatile! nil) l_items (volatile! nil) l_fileItemStream (volatile! nil) l_fileItem (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_fileUpload (AbFileUpload/jnew_1 (AbFileItemFactory/jnew_0)))
            (vreset! l_iterator (JR/invoke @l_fileUpload :jm_getItemIterator_1 @l_httpServletRequest))
            (vreset! l_items (JR/jvm-new java.util.ArrayList))
            (JR/jwhile false false (JR/invoke @l_iterator :jm_hasNext_0)
                (vreset! l_fileItemStream (JR/invoke @l_iterator :jm_next_0))
                (JR/scall 'HttpFileUploadUtil :jm_log_1 @l_fileItemStream)
                (vreset! l_fileItem (AbFileItem/jnew_3 (JR/invoke @l_fileItemStream :jm_getName_0) (JR/invoke @l_fileItemStream :jm_getFieldName_0) (JR/invoke (JR/scall 'FileItemUtil :jm_getInstance_0) :jm_getBytes_1 @l_fileItemStream)))
                (JR/invoke @l_items :jm_add_1 @l_fileItem))
            (JR/jreturn @l_items))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "get()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'AbFileUploadFactory :jm_getFileItemStreamList_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_getFileItemStreamList_1)

    
(defn jm_getFileItemList_1 [this p_httpServletRequest]
  (let [ l_httpServletRequest (volatile! p_httpServletRequest) l_abFileUpload (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_abFileUpload (AbFileUpload/jnew_1 (AbFileItemFactory/jnew_0)))
            (JR/jreturn (JR/invoke @l_abFileUpload :jm_parseRequest_1 @l_httpServletRequest)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "get()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'AbFileUploadFactory :jm_getFileItemList_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_getFileItemList_1)



