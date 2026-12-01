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
;; package admin.tags

(ns MultipartRequestParamForwardTag (:require-macros [JR]))

(JR/register 'MultipartRequestParamForwardTag 'CustomTagSupport '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :page nil)
  (JR/fdefault this :command nil)
  (JR/fdefault this :paramVector nil)
  this)

(defn jinit_0 [this]
  (CustomTagSupport/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'MultipartRequestParamForwardTag)] (jinit_0 o) o))

    
(defn jm_setPage_1 [this p_page]
  (let [ l_page (volatile! p_page)]
        (JR/fset this :page @l_page)))
(JR/signature 'MultipartRequestParamForwardTag :jm_setPage_1 "Ljava/lang/String;" 'jm_setPage_1)

    
(defn jm_setCommand_1 [this p_command]
  (let [ l_command (volatile! p_command)]
        (JR/fset this :command @l_command)))
(JR/signature 'MultipartRequestParamForwardTag :jm_setCommand_1 "Ljava/lang/String;" 'jm_setCommand_1)

    
(defn jm_setParamVector_1 [this p_paramVector]
  (let [ l_paramVector (volatile! p_paramVector)]
        (JR/fset this :paramVector @l_paramVector)))
(JR/signature 'MultipartRequestParamForwardTag :jm_setParamVector_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setParamVector_1)

    
(defn jm_doStartTag_0 [this]
  (let [ l_parentTag (volatile! nil) l_hashMap (volatile! nil) l_multipartRequestParamForwardHelper (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_parentTag (JR/invoke this :jm_getParent_0))
            (JR/invoke (JR/scall 'ParentInventoryTagHelper :jm_getInstance_0) :jm_isValid_2 this @l_parentTag)
            (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'AbTagData "PARENT") @l_parentTag)
            (vreset! l_multipartRequestParamForwardHelper (MultipartRequestParamForwardHelper/jnew_5 @l_parentTag (JR/fget this :page) (JR/fget this :command) (JR/fget this :paramVector) (JR/fget this :pageContext)))
            (JR/invoke @l_multipartRequestParamForwardHelper :jm_forward_0)
            (JR/jreturn javax.servlet.jsp.tagext.Tag/SKIP_BODY))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn javax.servlet.jsp.tagext.Tag/SKIP_BODY))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn javax.servlet.jsp.tagext.Tag/SKIP_BODY)) :else (throw jt))))))))



