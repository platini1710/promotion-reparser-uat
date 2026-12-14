{{/* vim: set filetype=mustache: */}}

{{- define "name" -}}
{{- printf "%s" .Chart.Name | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "chart" -}}
{{- printf "%s-%s" .Chart.Name .Chart.Version | replace "+" "_" | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "imagePullSecret" -}}
{{- $reg := .Values.image.pullSecret.registry -}}
{{- $usr := .Values.image.pullSecret.username -}}
{{- $pwd := .Values.image.pullSecret.password -}}
{{- $auth := printf "%s:%s" $usr $pwd | b64enc -}}
{{- printf "{\"auths\":{\"%s\":{\"username\":\"%s\",\"password\":\"%s\",\"auth\":\"%s\"}}}" $reg $usr $pwd $auth -}}
{{- end -}}
